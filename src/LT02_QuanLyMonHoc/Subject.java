package LT02_QuanLyMonHoc;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Subject {
    private String code;
    private String name;
    private int credits;
    private LocalDate startDate;

    public Subject(String code, String name, int credits, LocalDate startDate) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.startDate = startDate;
    }
    public Subject()
    {}

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return "Mon hoc: code: " + this.getCode() + ", ten: " + this.getName() + ", tin chi: " + this.getCredits() + ", bat dau: " + this.getStartDate();
    }

    public void inputData(Scanner scanner) {
        System.out.print("Nhap code: ");
        this.setCode(scanner.nextLine());
        System.out.print("Nhap name: ");
        this.setName(scanner.nextLine());
        System.out.print("Nhap credits: ");
        while(true)
        {
            int credits;
            try
            {
                credits = Integer.parseInt(scanner.nextLine());
                if(credits < 0 || credits > 10)
                {
                    throw new IllegalArgumentException();
                }
                this.setCredits(credits);
                break;
            }
            catch(NumberFormatException e)
            {
                System.out.println("Nhap credits la so !");
            }
            catch(IllegalArgumentException e)
            {
                System.out.println("Nhap > 0 va < 10 !");
            }
        }
        System.out.print("Nhap ngay bat dau: ");
        while (true)
        {
            LocalDate date;
            try
            {
                System.out.print("Nhap ngay (yyyy-MM-dd): ");

                date = LocalDate.parse(scanner.nextLine());
                if (date.isBefore(LocalDate.now()))
                {
                    throw new IllegalArgumentException();
                }
                this.setStartDate(date);
                break;
            }
            catch (DateTimeParseException e)
            {
                System.out.println("Ngay khong hop le!");
            }
            catch(IllegalArgumentException e)
            {
                System.out.println("Ngay bat dau phai lon hon hien tai !");
            }
        }
    }
}
