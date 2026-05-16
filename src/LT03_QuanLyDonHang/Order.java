package LT03_QuanLyDonHang;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private List<Product> products;
    public static int serial_id = 1;
    public Order() {
        this.products = new ArrayList<>();
        this.orderId = serial_id;
        serial_id++;
    }

    public Order(int orderId, List<Product> products) {
        this.orderId = orderId;
        this.products = products;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    public double getTotalPrice() {
        double totalPrice = 0;
        for (Product product : products) {
            totalPrice += product.getPrice();
        }
        return totalPrice;
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        for(Product product : products) {
            System.out.println(product.toString());
        }
        System.out.println("Total price: " + getTotalPrice());
    }
}
