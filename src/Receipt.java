import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Receipt {
    private String shopName;
    private ArrayList<String> items;
    private double subtotal;
    private double tax;
    private double discount;
    private double netTotal;
    private double paid;
    private double change;

    public Receipt(String shopName) {
        this.shopName = shopName;
        this.items = new ArrayList<>();
    }

    public void addItem(String itemName, int quantity, double price) {
        double itemTotal = quantity * price;
        String line = String.format("%s x%d = %.2f บาท",
                itemName, quantity, itemTotal);
        items.add(line);
    }

    public void setPayment(double total, double discount, double paid) {
        this.subtotal = total;
        this.tax = total * 0.07;
        this.discount = discount;

        this.netTotal = total + tax - discount;

        this.paid = paid;
        this.change = paid - this.netTotal;
    }

    public void print() {
        String receiptNumber = SalesLogger.logSale(items, subtotal, tax, discount, netTotal, paid, change);

        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     " + shopName + "      ║");
        System.out.println("║   เลขที่: " + receiptNumber + "           ║");
        System.out.println("╠════════════════════════════════════╣");

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("  " + now.format(formatter));
        System.out.println("────────────────────────────────────");

        for (String item : items) {
            System.out.println("  " + item);
        }

        System.out.println("────────────────────────────────────");

        System.out.printf("  ยอดรวม:        %10.2f บาท\n", subtotal);

        System.out.printf("  VAT (7%%):      %10.2f บาท\n", tax);

        if (discount > 0) {
            System.out.printf("  ส่วนลด (10%%):  -%10.2f บาท\n", discount);
        }

        System.out.println("────────────────────────────────────");

        System.out.printf("  ยอดสุทธิ:      %10.2f บาท\n", netTotal);

        System.out.println("────────────────────────────────────");

        System.out.printf("  รับเงิน:        %10.2f บาท\n", paid);
        System.out.printf("  เงินทอน:        %10.2f บาท\n", change);

        System.out.println("╚════════════════════════════════════╝");
        System.out.println("     ขอบคุณที่ใช้บริการค่ะ 🙏");
        System.out.println();
    }
}