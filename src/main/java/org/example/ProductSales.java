package org.example;

public class ProductSales {

    private final int[][] sales = {
            {300, 150, 700},
            {250, 200, 600}
    };
    private final String[] years = {"YEAR 1", "YEAR 2"};
    private final String[] quarters = {"QUARTER 1", "QUARTER 2", "QUARTER 3"};


    public int[][] getSales() {
        return sales;
    }

    public String[] getYears() {
        return years;
    }

    public String[] getQuarters() {
        return quarters;
    }


    //Calculates the total for a single year
    public int getYearlyTotal(int yearIndex) {
        int yearlyTotal = 0;
        for (int j = 0; j < sales[yearIndex].length; j++) {
            yearlyTotal += sales[yearIndex][j];
        }
        return yearlyTotal;
    }

    //Calculates the grand total of all sales
    public int getGrandTotal() {
        int grandTotal = 0;
        for (int[] row : sales) {
            for (int val : row) {
                grandTotal += val;
            }
        }
        return grandTotal;
    }

    // Calculates the average of all sales
    public double getAverageSales() {
        double grandTotal = getGrandTotal(); // Use the other method
        int totalElements = sales.length * sales[0].length;
        return grandTotal / totalElements;
    }

    //Finds the highest sale value
    public int getMaxSale() {
        int max = Integer.MIN_VALUE; // FIX: Start at the smallest possible value
        for (int[] row : sales) {
            for (int val : row) {
                if (val > max) {
                    max = val; // FIX: This logic was missing
                }
            }
        }
        return max;
    }

    //Finds the lowest single sale value
    public int getMinSale() {
        int min = Integer.MAX_VALUE; // FIX: Start at the largest possible value
        for (int[] row : sales) {
            for (int val : row) {
                if (val < min) {
                    min = val; // FIX: This logic was missing
                }
            }
        }
        return min;
    }
}