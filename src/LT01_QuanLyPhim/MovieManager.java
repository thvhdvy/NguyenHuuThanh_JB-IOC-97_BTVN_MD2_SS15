package LT01_QuanLyPhim;

import java.util.ArrayList;

public class MovieManager <T>{
    private ArrayList<Movie> movieList;
    public MovieManager(){
        movieList = new ArrayList<>();
    }

    public ArrayList<Movie> getMovieList() {
        return movieList;
    }

    public void setMovieList(ArrayList<Movie> movieList) {
        this.movieList = movieList;
    }

    public void addMovie(Movie movie){
        movieList.add(movie);
    }
    public void removeMovie(Movie movie){
        movieList.remove(movie);
    }
    public void updateMovie(int index, Movie movie){
        movieList.set(index, movie);
    }

    public void displayAllMovie(){
        for(Movie m : this.movieList)
        {
            System.out.println(m.toString());
        }
    }

    public Movie getMovie(int id){
        for (Movie m : this.getMovieList())
        {
            if(id == m.getId())
            {
                return m;
            }
        }
        return null;
    }

    public void findMovieByTitle(String title){
        for (Movie m : this.getMovieList())
        {
            if(m.getTitle().equalsIgnoreCase(title))
            {
                System.out.println(m.toString());
            }
        }
    }
    public void filterByRating(double rating){
        for (Movie m : this.getMovieList())
        {
            if(m.getRating() >= rating)
            {
                System.out.println(m.toString());
            }
        }
    }

}
