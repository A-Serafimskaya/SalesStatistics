package ru.netology.stats;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class StatsServiceTest {

    @Test
    void shouldFindTheMinestAmount() {
        StatsService service = new StatsService();
        double[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int expectedDay = 9;
        int actualDay = service.getMinMonth(sales);
        Assertions.assertEquals(expectedDay, actualDay);

    }

    @Test
    void shouldFindTheMaxestAmount() {
        StatsService service = new StatsService();
        double[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int expectedDay = 8;
        int actualDay = service.getMaxMonth(sales);
        Assertions.assertEquals(expectedDay, actualDay);
    }

    @Test
    void shouldFindTheSum() {
        StatsService service = new StatsService();
        double[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        double expectedSum = 180;
        double actualSum = service.getTheSum(sales);
        Assertions.assertEquals(expectedSum, actualSum);
    }

    @Test
    void shouldFindTheAverageSum() {
        StatsService service = new StatsService();
        double[] sales = {8, 15, 13, 15, 17, -20, 19, 20, 7, 14, 14, 18};
        double expectedAverage = 11.666666666666666;
        double actualAverage = service.getAverageSum(sales);
        Assertions.assertEquals(expectedAverage, actualAverage);

    }

    @Test
    void shouldFindTheNumberAboveAverage() {
        StatsService service = new StatsService();
        double[] sales = {8, 15, 13, 15, 17, -20, 19, 20, 7, 14, 14, 18};
        double expectedNum = 9;
        double actualNum = service.getANumberAboveAverage(sales);
        Assertions.assertEquals(expectedNum, actualNum);
    }

    @Test
    void shouldFindTheNumberBelowAverage() {
        StatsService service = new StatsService();
        double[] sales = {8, 15, 13, 15, 17, -20, 19, 20, 7, 14, 14, 18};
        double expectedNum = 3;
        double actualNum = service.getANumberBelowAverage(sales);
        Assertions.assertEquals(expectedNum, actualNum);
    }
}







