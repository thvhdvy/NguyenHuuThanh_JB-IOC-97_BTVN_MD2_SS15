package LT03_QuanLyDonHang;

import java.util.ArrayList;

public class ProductManager {
    private ArrayList<Product> products;

    public ProductManager() {
        products = new ArrayList<>();
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void setProducts(ArrayList<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(int id)
            throws ProductNotFoundException {

        boolean removed =
                products.removeIf(p -> p.getId() == id);

        if (!removed) {
            throw new ProductNotFoundException(
                    "Khong tim thay san pham co id: " + id
            );
        }
    }

    public Product getProduct(int id) throws ProductNotFoundException {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        throw new ProductNotFoundException("Khong tim thay san pham");
    }

    public void displayProducts() {
        for (Product p : products) {
            System.out.println(p.toString());
        }
    }


}
