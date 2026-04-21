package Statistics;

import java.util.List;

public class Statistics {

    public static double mean(List<Double> nums) {
        return nums.stream()
                .mapToDouble(d -> d)

                .average()
                .orElse(0);
    }

    public static double median(List<Double> nums) {
        if (nums.isEmpty()) return 0;

        List<Double> sorted = nums.stream()
                .sorted()
                .toList();

        int size = sorted.size();

        if (size % 2 == 0)
            return (sorted.get((size / 2) - 1) + sorted.get(size / 2)) / 2;


        else
            return sorted.get(size / 2);

    }

    public static double variance(List<Double> nums)
    {
        if (nums.isEmpty())
            return 0;

        double mean = mean(nums);

        return nums.stream()
                .mapToDouble(n -> Math.pow(n - mean, 2))
                .average()
                .orElse(0);
    }

    public static long diversity(List<String> x) { // x is for either genre or difficulty

        return x.stream()
                .distinct()
                .count();
    }


    public static String formatStatsLine(List<Double> ratings, List<String> x) {

        if (ratings == null || ratings.isEmpty()) {
            return "Mean: 0, Median: 0, Variance: 0, Diversity: 0\n\n";
        }
        double mean = mean(ratings);
        double median = median(ratings);
        double variance = variance(ratings);
        long diversity = diversity(x);



        return String.format(
                "Mean: %.2f, Median: %.2f, Variance: %.2f, Diversity: %d%n%n",
                mean, median, variance, diversity
        );
    }
}