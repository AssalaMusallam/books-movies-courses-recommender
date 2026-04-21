package Recommender;
import items.*;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class Recommender<T extends Item<T>> {

    public List<T> recommend(User u, List<T> items, Predicate<T> p, int N) {
        return items.parallelStream()
                .filter(p)
                .sorted(Comparator.comparingDouble((T i) -> i.getScore(u)).reversed())
                .skip(N)
                .limit(3).toList();

    }
}