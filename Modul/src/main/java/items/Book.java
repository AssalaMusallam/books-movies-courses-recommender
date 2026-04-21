package items;

import java.io.Serializable;

public class Book extends Item<Book> implements Serializable {
    private String author;
    private String genre;
    private String goodreads;

    public Book(String id, String title, double rating, String genre, String author ,String goodreads) {
        super(id, title, rating);
        this.author = author;
        this.genre = genre;
        this.goodreads = goodreads;
    }

    public String getAuthor() {
        return author;
    }
    public String getGenre() {
        return genre;
    }
    public String getGoodreads() {
        return goodreads;
    }

    @Override
    public double getScore(User u) {
        double score = rating;
        if (u.getPreferredGenre().contains(genre))
            score += 2.0;
        if (author.equalsIgnoreCase(u.getPreferredAuthor()))
            score += 1.5;
        if (rating >= u.getMinRating())
            score += 1.0;
        return score;
    }
}
