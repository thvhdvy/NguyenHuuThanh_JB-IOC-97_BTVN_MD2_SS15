package LT01_QuanLyPhim;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Movie {
    private int id;
    private String title;
    private String director;
    private LocalDate releaseDate;
    private double rating;

    public Movie(int id, String title, String director, LocalDate releaseDate, double rating) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    public Movie()
    {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void inputData(Scanner sc)
    {
        System.out.print("Nhap ID phim: ");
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
        System.out.print("Nhap tieu de phim: ");
        this.setTitle(sc.nextLine());
        System.out.print("Nhap dao dien: ");
        this.setDirector(sc.nextLine());
        System.out.print("Nhap ngay phat hanh: ");
        while (true)
        {
            LocalDate date;
            try
            {
                System.out.print("Nhap ngay (yyyy-MM-dd): ");

                date = LocalDate.parse(sc.nextLine());
                this.setReleaseDate(date);
                break;
            }
            catch (DateTimeParseException e)
            {
                System.out.println("Ngay khong hop le!");
            }
        }
        System.out.print("Nhap rating: ");
        while(true)
        {
            double rating;
            try
            {
                rating = Double.parseDouble(sc.nextLine());
                if(rating < 0.0 || rating > 10.0)
                {
                    throw new IllegalArgumentException();
                }
                this.setRating(rating);
                break;
            }
            catch(NumberFormatException e)
            {
                System.out.println("Nhap rating la so !");
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Rating khong hop le!");
            }
        }
    }
    @Override
    public String toString()
    {
        return ("Movie: id: " + this.getId() + ", title: " + this.getTitle() + ", director: " + this.getDirector() + ", releaseDate: " + this.getReleaseDate() + ", rating: " + this.getRating() + "\n");
    }
}
