package LT03;

import java.util.*;

public class StoreManagementSystem {
    private static List<Product> productList = new ArrayList<>();
    private static Map<String, Order> orderMap = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> addProduct();
                    case 2 -> deleteProduct();
                    case 3 -> displayAllProducts();
                    case 4 -> createOrder();
                    case 5 -> addProductToOrder();
                    case 6 -> displayOrder();
                    case 0 -> System.out.println("Tạm biệt Ái Diễm!");
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
                choice = -1;
            }
        } while (choice != 0);
    }

    private static void printMenu() {
        System.out.println("\n============== MENU ==============");
        System.out.println("1. Thêm sản phẩm\n2. Xóa sản phẩm\n3. Hiển thị sản phẩm");
        System.out.println("4. Tạo đơn hàng\n5. Thêm sản phẩm vào đơn hàng\n6. Hiển thị đơn hàng");
        System.out.println("0. Thoát\nLựa chọn của bạn: ");
    }

    // Logic xử lý Exception nghiệp vụ
    private static void addProduct() throws InvalidPriceException {
        System.out.print("Nhập ID: "); int id = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập tên: "); String name = sc.nextLine();
        System.out.print("Nhập giá: "); double price = Double.parseDouble(sc.nextLine());

        if (price <= 0) throw new InvalidPriceException("Giá sản phẩm phải > 0!");
        productList.add(new Product(id, name, price));
        System.out.println("Thêm thành công!");
    }

    private static void deleteProduct() throws DataNotFoundException {
        System.out.print("Nhập ID cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());
        boolean removed = productList.removeIf(p -> p.getId() == id);
        if (!removed) throw new DataNotFoundException("Sản phẩm ID " + id + " không tồn tại!");
        System.out.println("Đã xóa sản phẩm.");
    }

    private static void createOrder() {
        System.out.print("Nhập mã đơn hàng (ví dụ: HD01): ");
        String code = sc.nextLine();
        orderMap.put(code, new Order(new Random().nextInt(1000)));
        System.out.println("Đã tạo đơn hàng " + code);
    }

    private static void addProductToOrder() throws DataNotFoundException {
        System.out.print("Nhập mã đơn: "); String oCode = sc.nextLine();
        if (!orderMap.containsKey(oCode)) throw new DataNotFoundException("Đơn hàng không tồn tại!");

        System.out.print("Nhập ID sản phẩm: "); int pId = Integer.parseInt(sc.nextLine());
        Product p = productList.stream().filter(prod -> prod.getId() == pId).findFirst()
                .orElseThrow(() -> new DataNotFoundException("Sản phẩm không tồn tại!"));

        orderMap.get(oCode).addProduct(p);
        System.out.println("Đã thêm " + p.getName() + " vào đơn " + oCode);
    }

    private static void displayAllProducts() {
        if (productList.isEmpty()) System.out.println("Danh sách trống!");
        else productList.forEach(System.out::println);
    }

    private static void displayOrder() throws DataNotFoundException {
        System.out.print("Nhập mã đơn: "); String code = sc.nextLine();
        if (!orderMap.containsKey(code)) throw new DataNotFoundException("Đơn hàng không tồn tại!");
        orderMap.get(code).displayOrderInfo();
    }
}
