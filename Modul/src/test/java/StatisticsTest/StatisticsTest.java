package StatisticsTest;

import Statistics.Statistics;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StatisticsTest {

    // mean()
    // test simple positive numbers
    @Test
    void t1() {
        List<Double> nums = List.of(1.0, 2.0, 3.0, 4.0);
        double result = Statistics.mean(nums);
        assertEquals(2.5, result, 1e-9);
    }

    // mean()
    // test single value
    @Test
    void t2() {
        List<Double> nums = List.of(5.0);
        double result = Statistics.mean(nums);
        assertEquals(5.0, result, 1e-9);
    }

    // mean()
    // empty list should return 0
    @Test
    void t3() {
        List<Double> nums = List.of();
        double result = Statistics.mean(nums);
        assertEquals(0.0, result, 1e-9);
    }

    // mean()
    // mix of negative & positive numbers
    @Test
    void t4() {
        List<Double> nums = List.of(-2.0, -1.0, 1.0, 2.0);
        double result = Statistics.mean(nums);
        assertEquals(0.0, result, 1e-9);
    }

    // mean()
    // all equal numbers → mean = same number
    @Test
    void t5() {
        List<Double> nums = List.of(3.3, 3.3, 3.3, 3.3);
        double result = Statistics.mean(nums);
        assertEquals(3.3, result, 1e-9);
    }

    // median():
    // odd-sized list
    @Test
    void t6() {
        List<Double> nums = List.of(5.0, 1.0, 3.0);
        double result = Statistics.median(nums);
        assertEquals(3.0, result, 1e-9);
    }

    // median():
    // even-sized list
    @Test
    void t7() {
        List<Double> nums = List.of(4.0, 1.0, 3.0, 2.0);
        double result = Statistics.median(nums);


        assertEquals(2.5, result, 1e-9);
    }

    // median
    // single element list
    @Test
    void t8() {
        List<Double> nums = List.of(10.0);
        double result = Statistics.median(nums);


        assertEquals(10.0, result, 1e-9);
    }

    // median
    // empty list returns 0
    @Test
    void t9() {
        List<Double> nums = List.of();
        double result = Statistics.median(nums);

        assertEquals(0.0, result, 1e-9);
    }

    // variance
    // test simple list
    @Test
    void t10() {
        List<Double> nums = List.of(1.0, 2.0, 3.0, 4.0);
        double result = Statistics.variance(nums);

        assertEquals(1.25, result, 1e-9);
    }

    // variance(
    // empty list → 0
    @Test
    void t11() {
        List<Double> nums = List.of();
        double result = Statistics.variance(nums);

        assertEquals(0.0, result, 1e-9);
    }

    // variance
    // equal numbers → always 0
    @Test
    void t12() {
        List<Double> nums = List.of(5.0, 5.0, 5.0, 5.0);

        double result = Statistics.variance(nums);

        assertEquals(0.0, result, 1e-9);
    }

    // variance():
    // single value → 0
    @Test
    void t13() {
        List<Double> nums = List.of(7.0);
        double result = Statistics.variance(nums);

        assertEquals(0.0, result, 1e-9);
    }

    // diversity():
    //
    // all distinct values
    @Test
    void t14() {
        List<String> x = List.of("Beginner", "Intermediate", "Advanced");
        long result = Statistics.diversity(x);
        assertEquals(3L, result);
    }

    // diversity():
    //
    // repeated values counted once
    @Test
    void t15() {
        List<String> x = List.of("Action", "Action", "Drama", "Drama", "Sci-Fi");
        long result = Statistics.diversity(x);

        assertEquals(3L, result);
    }

    // diversity():
    // empty list
    @Test
    void t16() {
        List<String> x = List.of();
        long result = Statistics.diversity(x);
        assertEquals(0L, result);
    }

    // diversity():
    // case sensitivity check
    @Test
    void t17() {
        List<String> x = List.of("action", "Action");

        long result = Statistics.diversity(x);
        assertEquals(2L, result);
    }

    // formatStatsLine()
    // null ratings → zero line
    @Test
    void t18() {
        String result = Statistics.formatStatsLine(null, List.of("A", "B"));
        assertEquals("Mean: 0, Median: 0, Variance: 0, Diversity: 0\n\n", result);
    }

    // formatStatsLine():
    //
    // empty ratings → zero line
    @Test
    void t19() {
        String result = Statistics.formatStatsLine(List.of(), List.of("A", "B"));
        assertEquals("Mean: 0, Median: 0, Variance: 0, Diversity: 0\n\n", result);
    }

    // formatStatsLine():
    //
    // correct formatted output
    @Test
    void t20() {
        List<Double> ratings = List.of(1.0, 2.0, 3.0, 4.0);
        List<String> x = List.of("A", "B", "A");

        String result = Statistics.formatStatsLine(ratings, x);

        String expected = String.format(

                "Mean: %.2f, Median: %.2f, Variance: %.2f, Diversity: %d%n%n",
                2.5, 2.5, 1.25, 2
        );

        assertEquals(expected, result);
    }

    // formatStatsLine()
    // diversity list null → throw exception
    @Test
    void t21() {
        List<Double> ratings = List.of(1.0, 2.0, 3.0);
        assertThrows(NullPointerException.class,
                () -> Statistics.formatStatsLine(ratings, null)
        );
    }
}
