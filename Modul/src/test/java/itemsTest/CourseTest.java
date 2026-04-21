package itemsTest;

import items.Course;
import items.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CourseTest {

    @Test
    public void testCourseCreation() {
        // Test code would go here
        Course c = new Course("C001", "Java Programming", 4.5, "Intermediate", "John Doe", "10 hours");
        assertEquals("C001", c.getId());
        assertEquals("Java Programming", c.getTitle());
        assertEquals(4.5, c.getRating());
        assertEquals("Intermediate", c.getDifficulty());
        assertEquals("John Doe", c.getInstructor());
        assertEquals("10 hours", c.getDuration());

    }

    @Test
    public void testGetScoreIncreases() {// All matching preferences
        // Test code would go here
        Course c = new Course("C001", "Java Programming", 4.5, "Intermediate", "John Doe", "10 hours");
        User u = new User("U001", "Alice", null, 4.0, "Intermediate", null, null, "John Doe");
        double score = c.getScore(u);
        assertEquals(4.5 + 2.0 + 1.5 + 1.0, score);
    }

    @Test
    public void testGetScoreNoIncreases() { //No matching preferences
        Course c = new Course("C001", "Java Programming", 3.5, "Beginner", "Jane Smith", "8 hours");
        User u = new User("U001", "Bob", null, 4.0, "Intermediate", null, null, "John Doe");
        double score = c.getScore(u);
        assertEquals(3.5, score);
    }

    @Test
    public void testGetScorePartialIncreases() { // Some matching preferences
        Course c = new Course("C001", "Java Programming", 4.0, "Intermediate", "Jane Smith", "12 hours");
        User u = new User("U001", "Charlie", null, 3.5, "Intermediate", null, null, "John Doe");
        double score = c.getScore(u);
        assertEquals(4.0 + 2.0 + 1.0, score);
    }



}
