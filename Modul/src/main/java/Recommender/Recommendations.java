package Recommender;
import items.*;
import java.util.List;

public class Recommendations {

    public static List<Book> topBooks
            (User u, List<Book> books, int N)
    {
        Recommender<Book> bookRec = new Recommender<Book>();
        return bookRec.recommend(u, books, b -> b.getRating()
                >= u.getMinRating(), N);
    }

    public static List<Movie> topMovies(User u, List<Movie> movies, int N) {

        Recommender<Movie> movieRec = new Recommender<Movie>();
        return movieRec.recommend(u, movies, m -> m.getRating()
                >= u.getMinRating(), N);
    }

    public static List<Course> topCourses(User u, List<Course> courses, int N) {


        Recommender<Course> courseRec = new Recommender<Course>();
        return courseRec.recommend(u, courses, c -> c.getRating() >= u.getMinRating(), N);
    }
}