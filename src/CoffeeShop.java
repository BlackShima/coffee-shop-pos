import java.util.Scanner;
import java.util.ArrayList;

public class CoffeeShop {

    private static ArrayList<MenuItem> menu = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        initializeMenu();

        boolean running = true;

        while (running) {
            displayMainMenu();

            System.out.print("เลือกเมนู: ");
            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    displayHeader();
                    processOrder(scanner);
                    break;
                case 2:
                    SalesLogger.displayDailySummary();
                    pressEnterToContinue(scanner);
                    break;
                case 3:
                    SalesLogger.generateDailySummary();
                    pressEnterToContinue(scanner);
                    break;
                case 4:
                    System.out.print("\nระบุเดือน (1-12): ");
                    int month = Integer.parseInt(scanner.nextLine());
                    System.out.print("ระบุปี (เช่น 2025): ");
                    int year = Integer.parseInt(scanner.nextLine());
                    SalesLogger.exportMonthlyTaxReport(month, year);
                    pressEnterToContinue(scanner);
                    break;
                case 0:
                    System.out.println("\n👋 ขอบคุณที่ใช้บริการ");
                    running = false;
                    break;
                default:
                    System.out.println("❌ กรุณาเลือกเมนูที่ถูกต้อง\n");
            }
        }

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   ☕ COFFEE SHOP POS SYSTEM ☕           ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  1. เปิดบิลขายสินค้า                          ║");
        System.out.println("║  2. ดูรายงานสรุปรายวัน                        ║");
        System.out.println("║  3. สร้างรายงานสรุปรายวัน                      ║");
        System.out.println("║  4. ส่งออกรายงานภาษีรายเดือน                   ║");
        System.out.println("║  0. ออกจากโปรแกรม                         ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    private static void initializeMenu() {
        menu.add(new MenuItem("Espresso", 45.00));
        menu.add(new MenuItem("Americano", 50.00));
        menu.add(new MenuItem("Cappuccino", 60.00));
        menu.add(new MenuItem("Latte", 65.00));
        menu.add(new MenuItem("Mocha", 70.00));
        menu.add(new MenuItem("Iced Coffee", 55.00));
        menu.add(new MenuItem("Thai Tea", 45.00));
    }

    private static void displayHeader() {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║        🛒 เปิดบิลขายสินค้า           ║");
        System.out.println("╚═══════════════════════════════════════╝\n");
    }

    private static void displayMenu() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│          📋 MENU                    │");
        System.out.println("├─────────────────────────────────────┤");

        for (int i = 0; i < menu.size(); i++) {
            System.out.printf("│ %d. %s  │\n", (i + 1), menu.get(i));
        }

        System.out.println("└─────────────────────────────────────┘\n");
    }

    private static void processOrder(Scanner scanner) {
        ArrayList<MenuItem> orderedItems = new ArrayList<>();
        ArrayList<Integer> quantities = new ArrayList<>();
        double totalAmount = 0;

        boolean ordering = true;

        while (ordering) {
            displayMenu();

            System.out.print("เลือกเมนู (1-" + menu.size() + ") หรือ 0 เพื่อชำระเงิน: ");
            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            if (choice == 0) {
                if (orderedItems.isEmpty()) {
                    System.out.println("❌ คุณยังไม่ได้สั่งอะไรเลย!\n");
                    continue;
                }
                ordering = false;
                break;
            }

            if (choice < 1 || choice > menu.size()) {
                System.out.println("❌ กรุณาเลือกเมนูที่ถูกต้อง\n");
                continue;
            }

            System.out.print("จำนวน (แก้ว): ");
            int quantity = 0;
            try {
                quantity = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                quantity = 0;
            }

            if (quantity <= 0) {
                System.out.println("❌ จำนวนต้องมากกว่า 0\n");
                continue;
            }

            MenuItem selectedItem = menu.get(choice - 1);
            orderedItems.add(selectedItem);
            quantities.add(quantity);

            double itemTotal = selectedItem.getPrice() * quantity;
            totalAmount += itemTotal;

            System.out.printf("✅ เพิ่ม %s x%d = %.2f บาท\n\n",
                    selectedItem.getName(), quantity, itemTotal);

            System.out.print(">> กด Enter เพื่อสั่งต่อ...");
            scanner.nextLine();
        }

        double discount = 0;
        double tax = 0;
        double netTotal = 0;

        System.out.println("\n═══════════════════════════════════════");
        System.out.printf("💰 ยอดรวม: %.2f บาท\n", totalAmount);

        System.out.print("\n⭐ เป็นสมาชิกหรือไม่? (Y/N): ");
        String isMember = scanner.nextLine().trim();

        if (isMember.equalsIgnoreCase("Y")) {
            discount = totalAmount * 0.10;
            System.out.println("✅ คุณได้รับส่วนลดสมาชิก 10%!");
            System.out.printf("   - ส่วนลด: %.2f บาท\n", discount);
        }

        tax = totalAmount * 0.07;

        netTotal = totalAmount + tax - discount;

        System.out.println("═══════════════════════════════════════");
        System.out.println("📊 สรุปยอดชำระ:");
        System.out.printf("   ยอดรวม:        %10.2f บาท\n", totalAmount);
        System.out.printf("   VAT (7%%):      %10.2f บาท\n", tax);
        if (discount > 0) {
            System.out.printf("   ส่วนลด (10%%):  -%10.2f บาท\n", discount);
        }
        System.out.println("   ─────────────────────────────");
        System.out.printf("   ยอดสุทธิ:      %10.2f บาท\n", netTotal);
        System.out.println("═══════════════════════════════════════");

        double paidAmount = 0;
        boolean validPayment = false;

        while (!validPayment) {
            System.out.print("\n💵 รับเงิน: ");
            try {
                paidAmount = Double.parseDouble(scanner.nextLine());

                if (paidAmount < netTotal) {
                    System.out.printf("❌ เงินไม่พอ! ขาดอีก %.2f บาท\n",
                            (netTotal - paidAmount));
                } else {
                    validPayment = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ กรุณาใส่ตัวเลขที่ถูกต้อง");
            }
        }

        Receipt receipt = new Receipt("☕ MY COFFEE SHOP ☕");

        for (int i = 0; i < orderedItems.size(); i++) {
            receipt.addItem(
                    orderedItems.get(i).getName(),
                    quantities.get(i),
                    orderedItems.get(i).getPrice()
            );
        }

        receipt.setPayment(totalAmount, discount, paidAmount);
        receipt.print();

        System.out.print("\n>> กด Enter เพื่อกลับเมนูหลัก...");
        scanner.nextLine();
    }

    private static void pressEnterToContinue(Scanner scanner) {
        System.out.print("\n>> กด Enter เพื่อดำเนินการต่อ...");
        scanner.nextLine();
    }
}