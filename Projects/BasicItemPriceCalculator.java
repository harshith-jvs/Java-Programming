// Basic item price calculator 

import java.util.Scanner;

public class project1 {
    public static void main(String[] args) {
        
        // Declaring the variables
        String item;
        int quantity;
        float priceEach;
        float total;
        char currency = '$';

        // Creating a scanner object 
        Scanner scanner = new Scanner(System.in);

        // Taking the input
        System.out.print("Item Name: ");
        item = scanner.nextLine();

        System.out.print("Price: ");
        priceEach = scanner.nextFloat();

        System.out.print("Quantity: ");
        quantity = scanner.nextInt();

        // Giving the final output
        total = priceEach * quantity;
        System.out.println("\nTotal: " + currency + total);
        scanner.close(); 
    }
}

