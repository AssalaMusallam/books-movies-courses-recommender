package itemsTest;

import items.Movie;
import items.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MovieTest {

    private Movie movie;

    @BeforeEach
    void setUp() {
        movie = new Movie("M001", "Inception", 4.8, "Sci-Fi", "Leonardo DiCaprio", "Christopher Nolan", 148, "https://www.imdb.com/title/tt1375666/");
    }

    @Test
    void testGetScoreAllMatch() {
        User u = new User(
                "U1",
                "Zaina",
                List.of("Sci-Fi"),
                4.5,
                "Intermediate",
                "Other Author",
                "Leonardo DiCaprio",
                "Other Instructor"
        );
        assertEquals(9.3, movie.getScore(u));
    }

    @Test
    void testGetScoreGenreOnlyMatch() {
        User u = new User("U2", "Zain", List.of("Sci-Fi"), 5.0, "Beginner", "Herman Melville", "Marlon Brando", "William Anderson");
        assertEquals(6.8, movie.getScore(u));
    }

    @Test
    void testGetScorePartialMatchActorOnlyMatch() {
        User u = new User("U3", "Zainab", List.of("Drama"), 4.0, "Intermediate", "Herman Melville", "Leonardo DiCaprio", "William Anderson");
        assertEquals(7.3, movie.getScore(u));
    }

    @Test
    void testGetScoreNoMatch() {
        User u = new User("U4", "Yousef", List.of("Romance"), 5.0, "Beginner", "Herman Melville", "Actor Y", "William Anderson");
        assertEquals(4.8, movie.getScore(u));
    }
}
