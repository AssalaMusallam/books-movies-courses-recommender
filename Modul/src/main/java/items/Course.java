package items;

import java.io.Serializable;

public class Course extends Item<Course> implements Serializable {

    private String difficulty;
    private String instructor;
    private String duration;

    public Course(String id, String title, double rating,
                  String difficulty, String instructor, String duration) {
        super(id, title, rating);

        this.difficulty = difficulty;
        this.instructor = instructor;
        this.duration = duration;
    }

    public String getDifficulty() {

        return difficulty;
    }
    public String getInstructor() {
        return instructor;
    }
    public String getDuration() {

        return duration;

    }

    @Override
    public double getScore(User u)
    {
        double score = rating;

        if (difficulty.equalsIgnoreCase(u.getPreferredDifficulty()))
            score += 2.0;

        if (instructor.equalsIgnoreCase(u.getPreferredInstructor()))
            score += 1.5;



        if (rating >= u.getMinRating())
            score += 1.0;

        return score;
    }
}
