import java.util.Locale;
import java.util.Scanner;

public class BillingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Tên khách hàng: ");
        String customerName = scanner.nextLine();

        System.out.print("Tên sản phẩm: ");
        String productName = scanner.nextLine();

        System.out.print("Giá: ");
        String priceInput = scanner.nextLine();
        long price = Long.parseLong(priceInput);

        System.out.print("Số lượng: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Thẻ thành viên (true/false): ");
        boolean isMember = Boolean.parseBoolean(scanner.nextLine());

        long subTotal = price * quantity;

        long discount = isMember ? (long) (subTotal * 0.10) : 0;

        long vat = (long) (subTotal * 0.08);

        long totalAmount = subTotal - discount + vat;

        Locale vnLocale = new Locale("vi", "VN");

        System.out.println("\n==================================");
        System.out.println("Khách hàng: " + customerName);
        System.out.println("Sản phẩm: " + productName);
        System.out.printf(vnLocale, "Giá: %,d VNĐ\n", price);
        System.out.println("Số lượng: " + quantity);
        System.out.printf(vnLocale, "Thành tiền: %,d VNĐ\n", subTotal);
        System.out.printf(vnLocale, "Giảm giá: %,d\n", discount);
        System.out.printf(vnLocale, "Tiền VAT: %,d\n", vat);
        System.out.printf(vnLocale, "Tổng tiền thanh toán: %,d VNĐ\n", totalAmount);
        System.out.println("==================================");

        scanner.close();
    }
}