package org.example;
// class implementing the IProductSales interface
public class ProductSales implements IProductSales {

    //finding the highest sales value
    @Override
    public int TotalSales(int[][] productSales) {
        int total = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                total += sale;
            }
        }
        return total;
    }
    //calculating the average sales value across all years and quarters
    @Override
    public double AverageSales(int[][] productSales) {
        int count = 0;
        int total = TotalSales(productSales);

        for (int[] year : productSales) {
            count += year.length;
        }
        return (double) total / count;
    }
    //calculating the average sales value across all years and quarters
    @Override
    public int MaxSale(int[][] productSales) {
        int max = productSales[0][0];
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale > max) {
                    max = sale;
                }
            }
        }
        return max;
    }
    //finding the lowest sales value
    @Override
    public int MinSale(int[][] productSales) {
        int min = productSales[0][0];
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale < min) {
                    min = sale;
                }
            }
        }
        return min;
    }
}