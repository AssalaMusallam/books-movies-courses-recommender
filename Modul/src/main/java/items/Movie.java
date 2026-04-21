package items;

import java.io.Serializable;

public class Movie extends Item<Movie> implements Serializable {

    private String director;
    private int durationMinutes;
    private String imdb;
    private String genre;
    private String mainActor;

    public Movie(String id, String title, double rating,
                 String genre, String mainActor,
                 String director, int durationMinutes, String imdb) {
        super(id, title, rating);

        this.genre = genre;
        this.mainActor = mainActor;
        this.director = director;
        this.durationMinutes = durationMinutes;
        this.imdb = imdb;
    }

    public String getGenre()
    { return genre;

    }
    public String getMainActor() {
        return mainActor;
    }
    public String getDirector() {
        return director;

    }
    public int getDurationMinutes() {
        return durationMinutes;
    }
    public String getIMDB() {
        return imdb;
    }

    @Override
    public double getScore(User u) {
        double score = rating;

        if (u.getPreferredGenre().contains(genre))
            score += 2.0;



        if (mainActor.equalsIgnoreCase(u.getPreferredActor()))
            score += 1.5;

        if (rating >= u.getMinRating())
            score += 1.0;

        return score;
    }


}
