package Hưng;

import java.util.*;
import java.text.NumberFormat;
import java.util.Locale;

abstract class Product {
    private String id;
    private String name;
    private double price;
    private String category;

    public Product(String id, String name, double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s - %s", id, name, formatMoney(price), category);
    }

    protected static String formatMoney(double m) {
        Locale vn = new Locale("vi", "VN");
        NumberFormat nf = NumberFormat.getCurrencyInstance(vn);
        return nf.format(m);
    }
}

class ElectronicProduct extends Product {
    private String imei;
    private int warrantyMonths;

    public ElectronicProduct(String id, String name, double price, String imei, int warrantyMonths) {
        super(id, name, price, "Electronic");
        this.imei = imei;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" (IMEI: %s, BH: %d tháng)", imei, warrantyMonths);
    }
}

class FoodProduct extends Product {
    private String expiryDate;

    public FoodProduct(String id, String name, double price, String expiryDate) {
        super(id, name, price, "Food");
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" (HSD: %s)", expiryDate);
    }
}

interface PaymentMethod {
    void pay(double amount, String customerName);
}

class CashPayment implements PaymentMethod {
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + Product.formatMoney(amount)
                + ". Thanh toán tiền mặt thành công.");
    }
}

class CreditCardPayment implements PaymentMethod {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + Product.formatMoney(amount)
                + ". Thanh toán bằng thẻ tín dụng (" + cardNumber + ") thành công.");
    }
}

class MomoPayment implements PaymentMethod {
    private String momoAccount;

    public MomoPayment(String momoAccount) {
        this.momoAccount = momoAccount;
    }

    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + Product.formatMoney(amount)
                + ". Thanh toán bằng Ví Momo (" + momoAccount + ") thành công.");
    }
}

class Order {
    private String customerName;
    private List<Product> products = new ArrayList<>();
    private PaymentMethod paymentMethod;

    public Order(String customerName) {
        this.customerName = customerName;
    }

    public void addProduct(Product p) {
        if (p != null) products.add(p);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : products) total += p.getPrice();
        return total;
    }

    public void setPaymentMethod(PaymentMethod pm) {
        this.paymentMethod = pm;
    }

    public void checkout() {
        if (paymentMethod == null) {
            System.out.println("Vui lòng chọn phương thức thanh toán trước khi checkout.");
            return;
        }
        double total = calculateTotal();
        paymentMethod.pay(total, customerName);
    }

    public void printOrder() {
        System.out.println("Đơn hàng của: " + customerName);
        for (Product p : products) System.out.println("  - " + p);
        System.out.println("Tổng tiền: " + Product.formatMoney(calculateTotal()));
    }
}

public class test {
    private static List<Product> productList = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MENU CHÍNH =====");
            System.out.println("1. Quản lý sản phẩm");
            System.out.println("2. Thanh toán đơn hàng");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> quanLySanPham();
                case 2 -> thanhToanDonHang();
                case 0 -> {
                    System.out.println("Kết thúc chương trình.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void quanLySanPham() {
        while (true) {
            System.out.println("\n--- Quản lý sản phẩm ---");
            System.out.println("1. Thêm sản phẩm điện tử");
            System.out.println("2. Thêm sản phẩm thực phẩm");
            System.out.println("3. Hiển thị tất cả sản phẩm");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            int c = Integer.parseInt(sc.nextLine());
            switch (c) {
                case 1 -> themSanPhamDienTu();
                case 2 -> themSanPhamThucPham();
                case 3 -> hienThiSanPham();
                case 0 -> { return; }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void themSanPhamDienTu() {
        System.out.print("Nhập mã SP: ");
        String id = sc.nextLine();
        System.out.print("Tên SP: ");
        String name = sc.nextLine();
        System.out.print("Giá: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("IMEI: ");
        String imei = sc.nextLine();
        System.out.print("Thời gian bảo hành (tháng): ");
        int warranty = Integer.parseInt(sc.nextLine());
        productList.add(new ElectronicProduct(id, name, price, imei, warranty));
        System.out.println("✅ Thêm sản phẩm điện tử thành công!");
    }

    private static void themSanPhamThucPham() {
        System.out.print("Nhập mã SP: ");
        String id = sc.nextLine();
        System.out.print("Tên SP: ");
        String name = sc.nextLine();
        System.out.print("Giá: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Hạn sử dụng (VD: 31/12/2025): ");
        String expiry = sc.nextLine();
        productList.add(new FoodProduct(id, name, price, expiry));
        System.out.println("✅ Thêm sản phẩm thực phẩm thành công!");
    }

    private static void hienThiSanPham() {
        if (productList.isEmpty()) {
            System.out.println("Chưa có sản phẩm nào.");
            return;
        }
        System.out.println("=== Danh sách sản phẩm ===");
        for (Product p : productList) System.out.println(p);
    }

    private static void thanhToanDonHang() {
        if (productList.isEmpty()) {
            System.out.println("⚠️ Chưa có sản phẩm nào để tạo đơn hàng!");
            return;
        }

        System.out.print("Tên khách hàng: ");
        String name = sc.nextLine();
        Order order = new Order(name);

        while (true) {
            hienThiSanPham();
            System.out.print("Nhập mã sản phẩm muốn thêm (hoặc 'x' để dừng): ");
            String id = sc.nextLine();
            if (id.equalsIgnoreCase("x")) break;
            Product p = timTheoMa(id);
            if (p != null) {
                order.addProduct(p);
                System.out.println("Đã thêm: " + p.getName());
            } else {
                System.out.println("Không tìm thấy sản phẩm!");
            }
        }

        System.out.println("\nChọn phương thức thanh toán:");
        System.out.println("1. Tiền mặt");
        System.out.println("2. Thẻ tín dụng");
        System.out.println("3. Ví Momo");
        System.out.print("Chọn: ");
        int pm = Integer.parseInt(sc.nextLine());
        switch (pm) {
            case 1 -> order.setPaymentMethod(new CashPayment());
            case 2 -> {
                System.out.print("Nhập số thẻ: ");
                String card = sc.nextLine();
                order.setPaymentMethod(new CreditCardPayment(card));
            }
            case 3 -> {
                System.out.print("Nhập tài khoản Momo: ");
                String momo = sc.nextLine();
                order.setPaymentMethod(new MomoPayment(momo));
            }
            default -> {
                System.out.println("Không hợp lệ. Thanh toán mặc định là tiền mặt.");
                order.setPaymentMethod(new CashPayment());
            }
        }

        System.out.println("\n=== Thông tin đơn hàng ===");
        order.printOrder();
        order.checkout();
    }

    private static Product timTheoMa(String id) {
        for (Product p : productList)
            if (p.getId().equalsIgnoreCase(id))
                return p;
        return null;
    }
}
