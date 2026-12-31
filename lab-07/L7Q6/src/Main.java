//Write programs that merge data from two text files namely product.txt and
//order.txt. (Please download the text file from the Web site.) The product.txt
//contains the ProductID, ProductName, ProductPrice separated by comma. The
//order.txt contains the OrderID, ProductID, OrderQuantiy separated by comma. You
//program will display the ProductID, ProductName, OrderQuantity, PricePerUnit and
//TotalPrice for each order. (You can use the String.split(), Integer.parseInt(String) and
//Double.parseDouble(String))

import java.util.*;
import java.io.*;

void main() {

    try{
        Scanner order = new Scanner(new FileInputStream("lab-07/Lab07/Lab07/order.txt"));

        System.out.printf("%-12s %-25s %10s %15s %12s%n", "ProductID", "ProductName", "Quantity", "PricePerUnit", "Total");
        while (order.hasNextLine()) {

            String line = order.nextLine();
            String[] orderdata = line.split(",");

            String orderID = orderdata[0];
            String productID = orderdata[1];
            int quantity = Integer.parseInt(orderdata[2]);

            Scanner product = new Scanner(new FileInputStream("lab-07/Lab07/Lab07/product.txt"));

            while (product.hasNextLine()) {
                String line2 = product.nextLine();
                String[] productdata = line2.split(",");

                if (productID.equals(productdata[0])) {

                    String productName = productdata[1];
                    double price = Double.parseDouble(productdata[2]);

                    double total = quantity * price;

                    System.out.printf("%-12s %-25s %10d %15.2f %12.2f%n", productID, productName, quantity, price, total);
                    break;
                }
            }
            product.close();
        }
        order.close();


    }catch (IOException e){
        System.out.println("Problem with File.");
    }
}