package Statistics;

import items.Item;
import items.Book;
import items.Movie;
import items.Course;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collector;

public class StatisticsCollector<T extends Item<T>>
        implements Collector<T, StatisticsCollector.Accumulator, String> {

    static class Accumulator {
        List<Double> ratings = new ArrayList<>();
        List<String> categories = new ArrayList<>();
    }

    public static <T extends Item<T>> StatisticsCollector<T> toStatistics() {
        return new StatisticsCollector<T>();
    }

    @Override
    public Supplier<Accumulator> supplier() {
        return Accumulator::new;
    }

    @Override
    public BiConsumer<Accumulator, T> accumulator() {
        return (acc, item) -> {
            acc.ratings.add(item.getRating());

            if (item instanceof Book b) acc.categories.add(b.getGenre());
            else if (item instanceof Movie m) acc.categories.add(m.getGenre());
            else if (item instanceof Course c) acc.categories.add(c.getDifficulty());
        };
    }

    @Override
    public BinaryOperator<Accumulator> combiner() {
        return (a1, a2) -> {
            a1.ratings.addAll(a2.ratings);
            a1.categories.addAll(a2.categories);
            return a1;
        };
    }

    @Override
    public Function<Accumulator, String> finisher() {
        return acc -> {
            if (acc.ratings.isEmpty()) return "No items.\n";

            double mean = acc.ratings.stream()
                    .mapToDouble(d -> d)
                    .average()
                    .orElse(0);

            List<Double> sorted = acc.ratings.stream().sorted().toList();

            double median = sorted.size() % 2 == 0
                    ? (sorted.get(sorted.size() / 2 - 1) + sorted.get(sorted.size() / 2)) / 2
                    : sorted.get(sorted.size() / 2);

            double variance = acc.ratings.stream()
                    .mapToDouble(n -> Math.pow(n - mean, 2))
                    .average()
                    .orElse(0);

            long diversity = acc.categories.stream().distinct().count();

            return String.format("Mean: %.2f, Median: %.2f, Variance: %.2f, Diversity: %d%n%n",
                    mean, median,variance, diversity);
        };
    }

    @Override
    public Set<Characteristics> characteristics() {
        return Collections.emptySet();
    }
}
