package LT02_QuanLyMonHoc;

import LT01_QuanLyPhim.Movie;

import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SubjectManager<Subject> subjectManager = new SubjectManager<Subject>();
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
                    System.out.println("Danh sach cac mon hoc: ");
                    subjectManager.display();
                    break;
                case 2:
                    Subject subject = new Subject();
                    subject.inputData(input);
                    subjectManager.add(subject);
                    break;


                case 3:
                    System.out.print("Nhap code mon hoc can xoa: ");
                    String code = input.nextLine();
                    Subject del_subject = null;
                    for(Subject s : subjectManager.getList())
                    {
                        if(s.getCode().equalsIgnoreCase(code))
                        {
                            del_subject = s;
                        }
                    }
                    if(del_subject != null)
                    {
                        subjectManager.remove(del_subject);
                    }
                    else
                    {
                        System.out.println("Khong tim thay mon hoc can xoa!");
                    }
                    break;
                case 4:
                    System.out.print("Nhap ten mon hoc de tim kiem: ");
                    String name = input.nextLine();
                    System.out.println("Danh sach mon hoc tim thay: ");
                    Optional<Subject> result = subjectManager.getList().stream()
                            .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                            .findFirst();
                    if (result.isPresent()) {
                        System.out.println(result.get());
                    }
                    else {
                        System.out.println("Khong tim thay mon hoc phu hop");
                    }
                    break;
                case 5:
                    System.out.print("Cac mon hoc co so tin chi > 3\n");
                    Optional<Subject> results = subjectManager.getList().stream()
                            .filter(s -> s.getCredits() > 3)
                            .findFirst();
                    if (results.isPresent()) {
                        System.out.println(results.get());
                    }
                    else {
                        System.out.println("Khong tim thay mon hoc phu hop");
                    }
                    break;
                case 6:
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
        System.out.println("Chon chuc nang: ");
        System.out.println("1. Hien thi danh sach mon hoc");
        System.out.println("2. Them mon hoc");
        System.out.println("3. Xoa mon hoc");
        System.out.println("4. Tim kiem mon hoc theo ten");
        System.out.println("5. Loc mon hoc theo tin chi");
        System.out.println("6. Thoat");
        System.out.print("Lua chon: ");
    }
}

