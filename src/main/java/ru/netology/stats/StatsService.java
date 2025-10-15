package ru.netology.stats;

public class StatsService {

    public int getMinMonth(double[] sales) {
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }
        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int getMaxMonth(double[] sales) {
        int maxMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                maxMonth = i; // запомним его как минимальный
            }
        }
        return maxMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public double getTheSum(double[] sales) {

        double sum = 0;
        for (int i = 0; i < sales.length; i++) {
            sum += sales[i];
        }
        return sum;
    }

    public double getAverageSum(double[] sales) {

        double average = 0;
        double sum = 0;
        for (int i = 0; i < sales.length; i++) {
            sum += sales[i];
        }
        average = sum / sales.length;
        return average;
    }

    public double getANumberAboveAverage(double[] sales) {

        int number = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > getAverageSum(sales)) {
                number = number + 1;
            }
        }
        return number;
    }

    public double getANumberBelowAverage(double[] sales) {
        
        int number = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < getAverageSum(sales)) {
                number = number + 1;
            }
        }
        return number;
    }
}