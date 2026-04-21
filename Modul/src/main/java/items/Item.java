package items;

import java.io.Serializable;

public abstract class Item<T extends Item<T>> implements Serializable {
    protected String id;
    protected String title;
    protected double rating;

    protected Item(String id, String title, double rating) {
        this.id = id;
        this.title = title;
        this.rating = rating;
    }

    public String getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public double getRating() {
        return rating;
    }

    public abstract double getScore(User u);
}
