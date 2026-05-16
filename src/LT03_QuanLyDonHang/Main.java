package LT03_QuanLyDonHang;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ProductManager productManager = new ProductManager();
        Map<String, Order> orders = new HashMap<>();
        boolean flag = true;
        while(flag){
            mainMenu();
            int n;
            while(true)
            {
                try
                {
                    n = Integer.parseInt(input.nextLine());
                    break;
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Vui long nhap so!");
                }
            }
            switch (n)
            {
                case 1:
                    System.out.println("Them san pham moi: ");
                    Product newProduct = new Product();
                    newProduct.inputData(input);
                    productManager.addProduct(newProduct);
                    break;
                case 2:
                    System.out.println("Xoa san pham: ");
                    System.out.println("Nhap id san pham muon xoa: ");
                    int del_id;
                    while(true)
                    {
                        try
                        {
                            del_id = Integer.parseInt(input.nextLine());
                            productManager.removeProduct(del_id);
                            break;
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Vui long nhap so!");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Danh sach san pham: ");
                    productManager.displayProducts();
                    break;
                case 4:
                    System.out.println("Tao don hang: ");
                    System.out.print("Nhap ma don hang: ");
                    String ma_don_hang = input.nextLine();
                    System.out.println("Nhap so san pham trong don hang: ");
                    int product_count;
                    while(true)
                    {
                        try
                        {
                            product_count = Integer.parseInt(input.nextLine());
                            break;
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Vui long nhap so!");
                        }
                    }
                    Order newOrder = new Order();
                    for(int i = 1; i <= product_count; i++)
                    {
                        System.out.print("Nhap id san pham: ");
                        int product_id;
                        while(true)
                        {
                            try
                            {
                                product_id = Integer.parseInt(input.nextLine());
                                newOrder.addProduct(productManager.getProduct(product_id));
                                break;
                            }
                            catch (NumberFormatException e)
                            {
                                System.out.println("Vui long nhap so!");
                            }
                        }
                    }
                    orders.put(ma_don_hang, newOrder);
                    break;
                case 5:
                    System.out.println("Them san pham vao don hang: ");
                    System.out.print("Nhap ma don hang: ");
                    String update_ma_don_hang = input.nextLine();
                    Order order = orders.get(update_ma_don_hang);
                    if(order == null)
                    {
                        System.out.println("Khong tim thay don hang!");
                        break;
                    }
                    System.out.print("Nhap id san pham: ");
                    int product_id;
                    while(true)
                    {
                        try
                        {
                            product_id = Integer.parseInt(input.nextLine());
                            order.addProduct(productManager.getProduct(product_id));
                            break;
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Vui long nhap so!");
                        }
                    }
                    orders.put(update_ma_don_hang, order);
                    break;
                case 6:
                    System.out.print("Nhap ma don hang: ");
                    String display_ma_don_hang = input.nextLine();
                    Order display_order = orders.get(display_ma_don_hang);
                    if(display_order == null)
                    {
                        System.out.println("Khong tim thay don hang!");
                        break;
                    }
                    else
                    {
                        display_order.displayOrder();
                    }
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh");
                    flag = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        }

    }

    public static void mainMenu()
    {
        System.out.println("======== MENU ==========");
        System.out.println("1. Them san pham");
        System.out.println("2. Xoa san pham");
        System.out.println("3. Hien thi san pham");
        System.out.println("4. Tao don hang");
        System.out.println("5. Them san pham vao don hang");
        System.out.println("6. Hien thi don hang");
        System.out.println("0. Thoat");
        System.out.print("Lua chon: ");
    }
}


