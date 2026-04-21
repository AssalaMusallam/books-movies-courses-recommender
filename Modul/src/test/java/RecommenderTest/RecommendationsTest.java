package RecommenderTest;
import Utils.RecommendationsWriter;

import Utils.CSVReader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class RecommendationsTest {

    static CSVReader reader;

    @BeforeAll
    static void setup() throws Exception {
        // Load CSV paths
        String booksPath   = getResourcePath("data/book.csv");
        String moviesPath  = getResourcePath("data/movies.csv");
        String coursesPath = getResourcePath("data/courses.csv");
        String usersPath   = getResourcePath("data/user.csv");

        // Read all CSVs
        reader = new CSVReader();
        reader.readAll(booksPath, moviesPath, coursesPath, usersPath);
    }

    @Test
    void generateRecommendationsFile() {
        // Output folder
        Path outputDir = Path.of("output");
        try {
            Files.createDirectories(outputDir);
        } catch (IOException e) {
            fail("Could not create output directory: " + e.getMessage());
        }

        Path outputFile = outputDir.resolve("recommendations.txt");

        // Call the writer
        RecommendationsWriter writer = new RecommendationsWriter();
        try {
            writer.writeRecommendations(outputFile.toString(), reader);
        } catch (Exception e) {
            fail("Exception while generating recommendations: " + e.getMessage());
        }

        // Assertions to make sure file exists and is not empty
        try {
            assertTrue(Files.exists(outputFile), "Output file should exist");
            assertTrue(Files.size(outputFile) > 0, "Output file should not be empty");
        } catch (IOException e) {
            fail("Could not verify output file: " + e.getMessage());
        }

    }
    private static String getResourcePath(String resource) throws Exception {
        URL url = RecommendationsTest.class.getClassLoader().getResource(resource);
        if (url == null) throw new RuntimeException("Resource not found: " + resource);
        return url.getPath();
    }

}