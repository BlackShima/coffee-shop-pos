import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class SalesLogger {
    private static final String CSV_FILE = "sales_records.csv";
    private static final String SUMMARY_FILE = "daily_summary.txt";
    private static int receiptCounter = 1;

    static {
        loadReceiptCounter();
    }

    private static void loadReceiptCounter() {
        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                receiptCounter++;
            }
        } catch (IOException e) {
            createCSVHeader();
        }
    }

    private static void createCSVHeader() {
        try (FileWriter writer = new FileWriter(CSV_FILE)) {
            writer.write("เลขที่ใบเสร็จ,วันที่,เวลา,รายการสินค้า,ยอดขาย,VAT,ส่วนลด,ยอดสุทธิ,รับเงิน,เงินทอน\n");
        } catch (IOException e) {
            System.err.println("❌ ไม่สามารถสร้างไฟล์ CSV ได้: " + e.getMessage());
        }
    }

    public static String logSale(ArrayList<String> items, double subtotal,
                                 double tax, double discount, double netTotal,
                                 double paid, double change) {

        String receiptNumber = String.format("RC%06d", receiptCounter);
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");

        String itemsList = String.join("; ", items);

        try (FileWriter writer = new FileWriter(CSV_FILE, true)) {
            String record = String.format("%s,%s,%s,\"%s\",%.2f,%.2f,%.2f,%.2f,%.2f,%.2f\n",
                    receiptNumber,
                    now.format(dateFormat),
                    now.format(timeFormat),
                    itemsList,
                    subtotal,
                    tax,
                    discount,
                    netTotal,
                    paid,
                    change
            );

            writer.write(record);
            receiptCounter++;

            System.out.println("✅ บันทึกข้อมูลสำเร็จ: " + receiptNumber);

        } catch (IOException e) {
            System.err.println("❌ ไม่สามารถบันทึกข้อมูลได้: " + e.getMessage());
        }

        return receiptNumber;
    }

    public static void generateDailySummary() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String today = now.format(dateFormat);

        double totalSales = 0;
        double totalVAT = 0;
        double totalDiscount = 0;
        double totalNet = 0;
        int transactionCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                if (data[1].equals(today)) {
                    totalSales += Double.parseDouble(data[4]);
                    totalVAT += Double.parseDouble(data[5]);
                    totalDiscount += Double.parseDouble(data[6]);
                    totalNet += Double.parseDouble(data[7]);
                    transactionCount++;
                }
            }

            try (FileWriter writer = new FileWriter(SUMMARY_FILE)) {
                writer.write("═════════════════════════════════════════\n");
                writer.write("   รายงานสรุปยอดขายประจำวัน\n");
                writer.write("   วันที่: " + today + "\n");
                writer.write("═════════════════════════════════════════\n\n");
                writer.write(String.format("จำนวนรายการ:        %5d รายการ\n", transactionCount));
                writer.write(String.format("ยอดขายรวม:      %,12.2f บาท\n", totalSales));
                writer.write(String.format("VAT (7%%):        %,12.2f บาท\n", totalVAT));
                writer.write(String.format("ส่วนลดรวม:      %,12.2f บาท\n", totalDiscount));
                writer.write(String.format("ยอดสุทธิรวม:    %,12.2f บาท\n", totalNet));
                writer.write("\n═════════════════════════════════════════\n");
                writer.write("หมายเหตุ: ใช้สำหรับส่งกรมสรรพากร\n");
            }

            System.out.println("✅ สร้างรายงานสรุปรายวันสำเร็จ: " + SUMMARY_FILE);

        } catch (IOException e) {
            System.err.println("❌ ไม่สามารถสร้างรายงานได้: " + e.getMessage());
        }
    }

    public static void displayDailySummary() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SUMMARY_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("❌ ยังไม่มีรายงานสรุป กรุณาสร้างรายงานก่อน");
        }
    }

    public static void exportMonthlyTaxReport(int month, int year) {
        String filename = String.format("tax_report_%02d_%d.txt", month, year);

        double totalSales = 0;
        double totalVAT = 0;
        double totalDiscount = 0;
        int transactionCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String[] dateParts = data[1].split("/");

                int recordMonth = Integer.parseInt(dateParts[1]);
                int recordYear = Integer.parseInt(dateParts[2]);

                if (recordMonth == month && recordYear == year) {
                    totalSales += Double.parseDouble(data[4]);
                    totalVAT += Double.parseDouble(data[5]);
                    totalDiscount += Double.parseDouble(data[6]);
                    transactionCount++;
                }
            }

            try (FileWriter writer = new FileWriter(filename)) {
                writer.write("═════════════════════════════════════════\n");
                writer.write("   รายงานภาษีมูลค่าเพิ่ม (VAT)\n");
                writer.write(String.format("   เดือน %02d/%d\n", month, year));
                writer.write("═════════════════════════════════════════\n\n");
                writer.write("ข้อมูลสำหรับยื่นแบบ ภ.ภ.30\n\n");
                writer.write(String.format("1. จำนวนรายการขาย:     %5d รายการ\n", transactionCount));
                writer.write(String.format("2. มูลค่าสินค้าก่อน VAT: %,12.2f บาท\n", totalSales));
                writer.write(String.format("3. ภาษีขาย (VAT 7%%):     %,12.2f บาท\n", totalVAT));
                writer.write(String.format("4. ส่วนลดรวม:            %,12.2f บาท\n", totalDiscount));
                writer.write(String.format("5. มูลค่ารวมทั้งสิ้น:    %,12.2f บาท\n", (totalSales + totalVAT - totalDiscount)));
                writer.write("\n═════════════════════════════════════════\n");
                writer.write("** ภาษีที่ต้องนำส่งกรมสรรพากร **\n");
                writer.write(String.format("   VAT 7%% = %,12.2f บาท\n", totalVAT));
                writer.write("═════════════════════════════════════════\n");
            }

            System.out.println("✅ สร้างรายงานภาษีสำเร็จ: " + filename);

        } catch (IOException e) {
            System.err.println("❌ ไม่สามารถสร้างรายงานได้: " + e.getMessage());
        }
    }
}