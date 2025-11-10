package org.example;

// class that produces and prints the Product Sales Report
public class Report {
    public static void main(String[] args) {

        //declaration of two-dimensional arrays for product sales report
        int[][] productSales = {
                {300, 150, 700}, // Year 1
                {250, 200, 600}  // Year 2
        };

        ProductSales ps = new ProductSales();

        int total = ps.TotalSales(productSales);
        double average = ps.AverageSales(productSales);
        int max = ps.MaxSale(productSales);
        int min = ps.MinSale(productSales);

        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("-----------------------------");
        System.out.println("Total sales:   " + total);
        System.out.println("Average sales: " + Math.round(average));
        System.out.println("Maximum sale:  " + max);
        System.out.println("Minimum sale:  " + min);
        System.out.println("-----------------------------");
    }
}

