package LT03;

import java.util.ArrayList;
import java.util.List;

class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public double getPrice() { return price; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return String.format("ID: %d | Tên: %-15s | Giá: %,.0f VNĐ", id, name, price);
    }
}

class Order {
    private int orderId;
    private List<Product> products = new ArrayList<>();

    public Order(int orderId) { this.orderId = orderId; }

    public void addProduct(Product p) { products.add(p); }

    public double calculateTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    public void displayOrderInfo() {
        System.out.println("--- Chi tiết đơn hàng #" + orderId + " ---");
        products.forEach(System.out::println);
        System.out.printf("TỔNG TIỀN: %,.0f VNĐ\n", calculateTotal());
    }
}
