package items;
import java.io.Serializable;
import java.util.List;

public class User implements Serializable {
    private String id;
    private String name;
    private List<String> preferredGenre;
    private String preferredAuthor;
    private double minRating;
    private String preferredDifficulty;
    private String preferredActor;
    private String preferredInstructor;

    public User(String id,String name, List<String> preferredGenre, double minRating,
                String preferredDifficulty, String preferredAuthor,
                String preferredActor, String preferredInstructor) {
        this.id = id;
        this.name = name;
        this.preferredGenre = preferredGenre;
        this.minRating = minRating;
        this.preferredDifficulty = preferredDifficulty;
        this.preferredAuthor = preferredAuthor;
        this.preferredActor = preferredActor;
        this.preferredInstructor = preferredInstructor;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public List<String> getPreferredGenre() {
        return preferredGenre;
    }
    public String getPreferredAuthor() {
        return preferredAuthor;
    }
    public double getMinRating() {
        return minRating;
    }
    public String getPreferredDifficulty() {
        return preferredDifficulty;
    }
    public String getPreferredActor() {
        return preferredActor;
    }
    public String getPreferredInstructor() {
        return preferredInstructor;
    }
}
