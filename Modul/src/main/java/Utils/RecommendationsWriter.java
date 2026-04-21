package Utils;

import Statistics.StatisticsCollector;
import items.*;
import Recommender.Recommender;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;


public class RecommendationsWriter {

    private final Recommender<Book> bookRec = new Recommender<Book>();
    private final Recommender<Movie> movieRec = new Recommender<Movie>();
    private final Recommender<Course> courseRec = new Recommender<Course>();

    public void writeRecommendations(String outputPath, CSVReader reader) throws Exception {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {

            reader.getUsers().stream().forEach(u -> {
                try {
                    writer.write("Top Recommendations for " + u.getName() + " (First round)\n\n");
                    writeItemRecommendations(writer, u, reader, 0);


                    writer.write("Next Recommendations for " + u.getName() + " (Second round)\n\n");
                    writeItemRecommendations(writer, u, reader, 3);

                    writer.write("------------------------------------\n\n");

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });

        }
    }

    private void writeItemRecommendations(BufferedWriter writer, User u, CSVReader reader, int N) throws Exception {
        List<Book> topBooks = bookRec.recommend(u, reader.getBooks(), i -> i.getRating() >= u.getMinRating(), N);
        writer.write("Books:\n");
        topBooks.stream()
                .map(b -> b.getTitle() + " ,Rating: " + b.getRating() + "\n(" + b.getAuthor() + ", " + b.getGenre() + ", " + b.getGoodreads() + ")\n\n")
                .forEach(line -> writeLine(writer, line));
        writer.write(topBooks.stream().collect(StatisticsCollector.toStatistics()));

        List<Movie> topMovies = movieRec.recommend(u, reader.getMovies(), i -> i.getRating() >= u.getMinRating(), N);
        writer.write("Movies:\n");

        topMovies.stream()
                .map(m -> m.getTitle() + " ,Rating: " + m.getRating() + "\n(" + m.getDirector() + ", " + m.getGenre() + ", " + m.getMainActor() + ", " + m.getDurationMinutes()
                        + " mins, " + m.getIMDB() + ")\n\n")
                .forEach(line -> writeLine(writer, line));
        writer.write(topMovies.stream().collect(StatisticsCollector.toStatistics()));

        List<Course> topCourses = courseRec.recommend(u, reader.getCourses(), i -> i.getRating() >= u.getMinRating(), N);
        writer.write("Courses:\n");

        topCourses.stream()
                .map(c -> c.getTitle() + " ,Rating: " + c.getRating() + "\n(" + c.getInstructor() + ", " + c.getDuration() + ", " + c.getDifficulty() + ")\n\n")
                .forEach(line -> writeLine(writer, line));
        writer.write(topCourses.stream().collect(StatisticsCollector.toStatistics()));
    }

    private static void writeLine(BufferedWriter w, String line) {
        try {
            w.write(line);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}