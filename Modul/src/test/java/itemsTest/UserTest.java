package itemsTest;
import items.User;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class UserTest {

    private User createAlice() {
        return new User(
                "U001",
                "Alice",
                List.of("Fiction", "Fantasy"),
                4.5,
                "Beginner",
                "J.K. Rowling",
                "Leonardo DiCaprio",
                "John Smith"
        );
    }

    private User createBob() {
        return new User(
                "U002",
                "Bob",
                List.of("Action", "Sci-Fi"),
                4.6,
                "Intermediate",
                "Christopher Nolan",
                "Christian Bale",
                "Michael Brown"
        );
    }

    private User createCharlie() {
        return new User(
                "U003",
                "Charlie",
                List.of("Drama", "Romance"),
                4.4,
                "Advanced",
                "Jane Austen",
                "Tom Hanks",
                "Jane Doe"
        );
    }

    private User createGeorge() {
        return new User(
                "U007",
                "George",
                List.of("Romance", "Drama"),
                4.3,
                "Beginner",
                "Harper Lee",
                "Leonardo DiCaprio",
                "William Anderson"
        );
    }

    private User createJulia() {
        return new User(
                "U010",
                "Julia",
                List.of("Fantasy", "Thriller"),
                4.5,
                "Intermediate",
                "J.K. Rowling",
                "Leonardo DiCaprio",
                "James Wilson"
        );
    }

    // Check Alice's full CSV row values
    @Test
    void t1() {
        User u = createAlice();

        assertEquals("U001", u.getId());
        assertEquals("Alice", u.getName());
        assertEquals(List.of("Fiction", "Fantasy"), u.getPreferredGenre());
        assertEquals(4.5, u.getMinRating());
        assertEquals("Beginner", u.getPreferredDifficulty());
        assertEquals("J.K. Rowling", u.getPreferredAuthor());
        assertEquals("Leonardo DiCaprio", u.getPreferredActor());
        assertEquals("John Smith", u.getPreferredInstructor());
    }

    // Check Bob’s genres, difficulty, and rating
    @Test
    void t2() {
        User u = createBob();

        assertEquals(List.of("Action", "Sci-Fi"), u.getPreferredGenre());
        assertEquals("Intermediate", u.getPreferredDifficulty());
        assertEquals(4.6, u.getMinRating());
        assertEquals("Christopher Nolan", u.getPreferredAuthor());
    }

    // Check Charlie’s genres order
    @Test
    void t3() {
        User u = createCharlie();

        List<String> genres = u.getPreferredGenre();
        assertEquals(2, genres.size());
        assertEquals("Drama", genres.get(0));
        assertEquals("Romance", genres.get(1));
    }

    // test Same Author Different User
    @Test
    void t4() {
        User alice = createAlice();
        User julia = createJulia();

        assertEquals("J.K. Rowling", alice.getPreferredAuthor());
        assertEquals("J.K. Rowling", julia.getPreferredAuthor());
        assertNotEquals(alice.getName(), julia.getName());
        assertNotEquals(alice.getId(), julia.getId());
    }

    // test Same Actor for multiple users
    @Test
    void t5() {
        User alice = createAlice();
        User george = createGeorge();
        User julia  = createJulia();

        assertEquals("Leonardo DiCaprio", alice.getPreferredActor());
        assertEquals("Leonardo DiCaprio", george.getPreferredActor());
        assertEquals("Leonardo DiCaprio", julia.getPreferredActor());
    }

    // Compare ratings between Bob and Charlie
    @Test
    void t6() {
        User bob = createBob();
        User charlie = createCharlie();

        assertTrue(bob.getMinRating() > charlie.getMinRating());
        assertEquals(4.6, bob.getMinRating());
        assertEquals(4.4, charlie.getMinRating());
    }

    // Check genres list not null and not empty
    @Test
    void t7() {
        User alice = createAlice();
        User bob = createBob();
        User julia = createJulia();

        assertNotNull(alice.getPreferredGenre());
        assertNotNull(bob.getPreferredGenre());
        assertNotNull(julia.getPreferredGenre());

        assertFalse(alice.getPreferredGenre().isEmpty());
        assertFalse(bob.getPreferredGenre().isEmpty());
        assertFalse(julia.getPreferredGenre().isEmpty());
    }

    // Check uniqueness of user IDs
    @Test
    void t8() {
        User alice   = createAlice();
        User bob     = createBob();
        User charlie = createCharlie();
        User george  = createGeorge();
        User julia   = createJulia();

        assertNotEquals(alice.getId(), bob.getId());
        assertNotEquals(alice.getId(), charlie.getId());
        assertNotEquals(alice.getId(), george.getId());
        assertNotEquals(alice.getId(), julia.getId());
    }
}
