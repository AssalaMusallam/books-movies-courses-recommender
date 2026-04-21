package RecommenderTest;

import Recommender.Recommender;
import items.User;
import items.Book;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RecommenderTest {

    @Test
    public void top3RecommendationsTest() {
        User u = new User("1", "Sara", List.of("Fantasy"), 3.0, "Easy", "AuthorA", "ActorA", "InstructorA");

        Book b1 = new Book("1", "A", 5.0, "Fantasy", "Author1", "linkA");
        Book b2 = new Book("2", "B", 4.5, "Fantasy", "Author2", "linkB");
        Book b3 = new Book("3", "C", 3.2, "Drama", "Author3", "linkC");
        Book b4 = new Book("4", "D", 1.0, "Comedy", "Author4", "linkD");

        List<Book> items = List.of(b1, b2, b3, b4);
        Recommender<Book> rec = new Recommender<Book>();

        List<Book> result = rec.recommend(u, items, i -> i.getRating() >= u.getMinRating(), 0);

        assertEquals(3, result.size());


        assertEquals("A", result.get(0).getTitle());
        assertEquals("B", result.get(1).getTitle());
        assertEquals("C", result.get(2).getTitle());
    }
}