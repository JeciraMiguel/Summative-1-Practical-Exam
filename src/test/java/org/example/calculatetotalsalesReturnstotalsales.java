package org.example;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


class ProductSalesTest {

    private ProductSales salesData;

    @BeforeEach
    void setUp() {
        salesData = new ProductSales();
    }

    @Test
    @DisplayName("Test the Grand Total calculation")
    void testGetGrandTotal() {

        int expectedTotal = 2200;
        assertEquals(expectedTotal, salesData.getGrandTotal());
    }

    @Test
    @DisplayName("Average Sales calculation")
    void testGetAverageSales() {
        double expectedAverage = 2200.0 / 6.0;
        assertEquals(expectedAverage, salesData.getAverageSales(), 0.001);
    }

    @Test
    @DisplayName("Finding the Maximum Sale")
    void testGetMaxSale() {
        // The highest value in the array is 700
        int expectedMax = 700;
        assertEquals(expectedMax, salesData.getMaxSale());
    }

    @Test
    @DisplayName("Finding Minimum Sale")
    void testGetMinSale() {
        // The lowest value in the array is 150
        int expectedMin = 150;
        assertEquals(expectedMin, salesData.getMinSale());
    }

    @Test
    @DisplayName("Test the Yearly Total for Year 1 (index 0)")
    void testGetYearlyTotal_Year1() {
        // Expected is 300 + 150 + 700 = 1150
        int expectedYear1Total = 1150;
        assertEquals(expectedYear1Total, salesData.getYearlyTotal(0));
    }

    @Test
    @DisplayName("Test the Yearly Total for Year 2 (index 1)")
    void testGetYearlyTotal_Year2() {
        // Expected is 250 + 200 + 600 = 1050
        int expectedYear2Total = 1050;
        assertEquals(expectedYear2Total, salesData.getYearlyTotal(1));
    }
}