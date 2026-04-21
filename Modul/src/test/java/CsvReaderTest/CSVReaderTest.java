package CsvReaderTest;
import Utils.CSVReader;
import items.Book;
import items.Course;
import items.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.net.URL;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
public class CSVReaderTest {

    static CSVReader reader;

    @BeforeAll
    static void setUp() throws Exception {
        String booksPath   = getResourcePath("data/book.csv");
        String moviesPath  = getResourcePath("data/movies.csv");
        String coursesPath = getResourcePath("data/courses.csv");
        String usersPath   = getResourcePath("data/user.csv");

        reader = new CSVReader();
        reader.readAll(booksPath, moviesPath, coursesPath, usersPath);
    }

    @Test
    void TestreadAll() {
        assertFalse(reader.getBooks().isEmpty(),"Books list should not be empty");
        assertFalse(reader.getMovies().isEmpty(),"Movies list should not be empty");
        assertFalse(reader.getCourses().isEmpty(),"Courses list should not be empty");
        assertFalse(reader.getUsers().isEmpty(),"Users list should not be empty");
    }

    @Test
    void Testbooks() {
        List<Book> books = reader.getBooks();
        Book b = books.get(0);
        assertNotNull(b.getId());
        assertTrue(b.getId().startsWith("B"), "Book id should start with 'B'");
        assertNotNull(b.getTitle());
        assertFalse(b.getTitle().isBlank(), "Book title should not be blank");
        assertTrue(b.getRating() > 0, "Book rating should be positive");
    }

    @Test
    void Testcourses() {
        List<Course> courses = reader.getCourses();
        assertFalse(courses.isEmpty(), "Courses list should not be empty");
        Course c = courses.get(0);
        assertNotNull(c.getId());
        assertNotNull(c.getTitle());
        assertTrue(c.getRating() > 0);
    }

    @Test
    void TestusersGenres() {
        List<User> u = reader.getUsers();
        User u1 = u.get(0);
        assertNotNull(u1.getPreferredGenre());
        assertFalse(u1.getPreferredGenre().isEmpty(), "User preferred genres should not be empty");
        assertNotNull(u1.getName());
        assertFalse(u1.getName().isBlank());
    }
    @Test
    void TestuserAuthor(){
        List<User> u = reader.getUsers();
        User u1 = u.get(0);
        assertNotNull(u1.getPreferredAuthor());
        assertFalse(u1.getPreferredAuthor().isEmpty(), "User preferred author should not be empty");
        assertNotNull(u1.getName());
        assertFalse(u1.getName().isBlank());
    }
    @Test
    void TestuserRating(){
        List<User> u = reader.getUsers();
        User u1 = u.get(0);
        assertNotNull(u1.getMinRating());
        assertTrue(u1.getMinRating() >= 0, "User minRating should be a valid positive value");
        assertNotNull(u1.getName());
        assertFalse(u1.getName().isBlank());
    }
    @Test
    void TestuserActor(){
        List<User> u = reader.getUsers();
        User u1 = u.get(0);
        assertNotNull(u1.getPreferredActor());
        assertFalse(u1.getPreferredActor().isEmpty(), "User preferred actor should not be empty");
        assertNotNull(u1.getName());
        assertFalse(u1.getName().isBlank());
    }


    private static String getResourcePath(String resource) throws Exception {
        URL url = CSVReaderTest.class.getClassLoader().getResource(resource);
        if (url == null) throw new RuntimeException("Resource not found: " + resource);
        return url.getPath();
}

}
