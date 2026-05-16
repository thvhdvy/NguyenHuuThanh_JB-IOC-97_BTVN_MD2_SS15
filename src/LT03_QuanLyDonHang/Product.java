package LT03_QuanLyDonHang;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Product {
    private int id;
    private String name;
    private double price;

    public Product() {
    }

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product " + "id=" + id + ", name=" + name + ", price=" + price;
    }

    public void inputData(Scanner sc)
    {
        System.out.print("Nhap ID san pham: ");
        while(true)
        {
            int id;
            try
            {
                id = Integer.parseInt(sc.nextLine());
                this.setId(id);
                break;
            }
            catch(NumberFormatException e)
            {
                System.out.println("Nhap ID la so !");
            }
        }
        System.out.print("Nhap ten san pham: ");
        this.setName(sc.nextLine());
        System.out.print("Nhap gia san pham: ");
        while(true)
        {
            double price;
            try
            {
                price = Double.parseDouble(sc.nextLine());
                if(price <= 0.0)
                {
                    throw new IllegalArgumentException();
                }
                this.setPrice(price);
                break;
            }
            catch(NumberFormatException e)
            {
                System.out.println("Nhap gia la so !");
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Gia san pham > 0!");
            }
        }
    }
}
