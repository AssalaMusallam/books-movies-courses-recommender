package itemsTest;

import items.Book;
import items.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    private Book book;

    @BeforeEach
    void setUp() {
        book = new Book("B014", "Once Upon A Broken Heart", 4.1, "Fantastic", "Stephanie Garber", "https://www.goodreads.com/book/show/55987278-once-upon-a-broken-heart");
    }

    @Test
    void testBookConstructor() {
        assertEquals("B014", book.getId());
        assertEquals("Once Upon A Broken Heart", book.getTitle());
        assertEquals(4.1, book.getRating());
        assertEquals("Fantastic", book.getGenre());
        assertEquals("Stephanie Garber", book.getAuthor());
        assertEquals("https://www.goodreads.com/book/show/55987278-once-upon-a-broken-heart", book.getGoodreads());
    }

    @Test
    void testGetScoreAllMatch() {
        User u = new User("U1", "Zaina", List.of("Fantastic"), 4.0, "Intermediate", "Stephanie Garber", "Marlon Brando", "William Anderson");

        assertEquals(8.6, book.getScore(u));
    }

    @Test
    void testGetScorePartialMatchGenreOnlyMatch() {
        User u = new User("U2", "Zain", List.of("Fantastic"), 5.0, "Beginner", "Herman Melville", "Marlon Brando", "William Anderson");
        assertEquals(6.1, book.getScore(u));
    }

    @Test
    void testGetScorePartialMatchAuthorOnlyMatch() {
        User u = new User("U3", "Zainab", List.of("Romance"), 4.0, "Intermediate", "Stephanie Garber", "Other Actor", "Other Instructor");
        assertEquals(6.6, book.getScore(u));
    }

    @Test
    void testGetScoreNoMatch() {
        User u = new User("U4", "Yousef", List.of("Romance"), 5.0, "Beginner", "Herman Melville", "Marlon Brando", "William Anderson");
        assertEquals(4.1, book.getScore(u));
    }
}
