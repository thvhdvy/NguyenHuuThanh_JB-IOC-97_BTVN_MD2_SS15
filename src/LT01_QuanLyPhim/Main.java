package LT01_QuanLyPhim;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MovieManager<Movie> movieManager = new MovieManager<Movie>();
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
                    Movie movie = new Movie();
                    movie.inputData(input);
                    movieManager.addMovie(movie);
                    break;
                case 2:
                    System.out.print("Nhap ID phim can xoa: ");
                    int del_id;
                    while(true)
                    {
                        try
                        {
                            del_id = Integer.parseInt(input.nextLine());
                            break;
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Vui long nhap so!");
                        }
                    }
                    Movie del_movie = movieManager.getMovie(del_id);
                    if(del_movie != null)
                    {
                        movieManager.removeMovie(del_movie);
                    }
                    else
                    {
                        System.out.println("Khong tim thay phim can xoa!");
                    }
                    break;
                case 3:
                    System.out.print("Nhap ID phim can sua: ");
                    int upd_id;
                    while(true)
                    {
                        try
                        {
                            upd_id = Integer.parseInt(input.nextLine());
                            break;
                        }
                        catch (NumberFormatException e)
                        {
                            System.out.println("Vui long nhap so!");
                        }
                    }
                    Movie upd_movie = movieManager.getMovie(upd_id);
                    upd_movie.inputData(input);
                    break;
                case 4:
                    System.out.println("Danh sach phim: ");
                    movieManager.displayAllMovie();
                    break;
                case 5:
                    System.out.print("Nhap tieu de phim de tim kiem: ");
                    String title = input.nextLine();
                    System.out.println("Danh sach phim tim thay: ");
                    movieManager.findMovieByTitle(title);
                    break;
                case 6:
                    System.out.print("Nhap rating toi thieu de loc: ");
                    double rating;
                    while(true)
                    {

                        try
                        {
                            rating = Double.parseDouble(input.nextLine());
                            if(rating < 0.0 || rating > 10.0)
                            {
                                throw new IllegalArgumentException();
                            }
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
                    System.out.println("Danh sach phim tim thay: ");
                    movieManager.filterByRating(rating);
                    break;
                case 7:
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
        System.out.println("1. Them phim");
        System.out.println("2. Xoa phim");
        System.out.println("3. Sua phim");
        System.out.println("4. Hien thi phim");
        System.out.println("5. Tim kiem phim theo ten");
        System.out.println("6. Loc phim theo rating");
        System.out.println("7. Thoat");
        System.out.print("Lua chon: ");
    }
}
