/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mattresssale;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class MattressSale {

    public static void main(String[] args) {
      


Scanner input = new Scanner(System.in);

// Single-dimensional array for product names
String[] products = {
"Cozy Nights Monarch",
"Restonic Barbados",
"Sealy Phuket"
};

// Two-dimensional array for monthly sales
int[][] sales = new int[3][3];

String[] months = {"August", "September", "October"};

// Enter monthly sales
for (int i = 0; i < products.length; i++) {

System.out.println("\nEnter sales for " + products[i]);

for (int j = 0; j < months.length; j++) {

System.out.print(months[j] + ": ");
sales[i][j] = input.nextInt();

}
}

// Calculate total sales per product
int[] productTotals = new int[3];

int totalProductsSold = 0;

for (int i = 0; i < products.length; i++) {

for (int j = 0; j < months.length; j++) {

productTotals[i] += sales[i][j];

}

totalProductsSold += productTotals[i];
}

// Calculate average sales per product
double averageSold = (double) totalProductsSold / products.length;

// Selling prices
double[] prices = {5000, 6000, 7000};

// Calculate total revenue
double totalSales = 0;

for (int i = 0; i < products.length; i++) {

totalSales += productTotals[i] * prices[i];

}

// Find most popular product
int highestSales = productTotals[0];
int popularIndex = 0;

for (int i = 1; i < products.length; i++) {

if (productTotals[i] > highestSales) {

highestSales = productTotals[i];
popularIndex = i;

}
}

// Display sales report
System.out.println("\n================================");
System.out.println(" MATTRESS SALES REPORT");
System.out.println("================================");

for (int i = 0; i < products.length; i++) {

System.out.println(products[i] + ": " + productTotals[i] + " sold");

}

System.out.println("--------------------------------");
System.out.println("Total Products Sold: " + totalProductsSold);

System.out.printf("Average Sold Per Product: %.2f%n", averageSold);

System.out.printf("Total Sales Revenue: R%.2f%n", totalSales);

System.out.println("Most Popular Product: " + products[popularIndex]);

System.out.println("================================");

input.close();
}
}


    }
}
