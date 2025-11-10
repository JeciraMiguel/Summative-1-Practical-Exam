package org.example;

public class SalesReport {
    public static void main(String[] args) {

        // 1. Create an instance of our data class
        // This one object now holds all our data and calculation logic.
        ProductSales salesData = new ProductSales();

        // --- PRINTING THE REPORT ---

        //Print a message
        System.out.println("PRODUCT SALES REPORT");
        System.out.println("---------------------------");

        // The header
        System.out.printf("%-18s ", "");
        // Get the quarters *from the object*
        for (String quarter : salesData.getQuarters()) {
            System.out.printf("%-7s", quarter);
        }
        System.out.printf("%-10s%n", "TOTAL");

        // Get the data *from the object* before we loop
        int[][] sales = salesData.getSales();
        String[] years = salesData.getYears();

        // Printing each year
        for (int i = 0; i < years.length; i++) {
            System.out.printf("%-18s", years[i]); // Print year name

            // Loop through the quarters for that year
            for (int j = 0; j < sales[i].length; j++) {
                int val = sales[i][j];
                System.out.printf("%-7d", val);
            }

            // Get the yearly total *from the object*
            int yearlyTotal = salesData.getYearlyTotal(i);
            System.out.printf("%-10d%n", yearlyTotal);
        }


        // Get all final calculations *from the object*

        System.out.println("Total sales: " + salesData.getGrandTotal());
        System.out.println("Average sales: " + String.format("%.2f", salesData.getAverageSales()));
        System.out.println("Maximum sale: " + salesData.getMaxSale());
        System.out.println("Minimum sale: " + salesData.getMinSale());
    }
}