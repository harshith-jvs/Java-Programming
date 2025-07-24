// Compund Interest Calculator 

import java.util.Scanner;

public class project2{
	public static void main(String[] args){

		Scanner scanner = new Scanner(System.in);

		// Principle Amount 
		System.out.print("Enter the Principle Amount: ");
		double principle = scanner.nextDouble();

		// Interest Rate
		System.out.print("Enter the Interest Rate(in %): ");
		double rate = scanner.nextDouble() / 100;

		// Times Compounded 
		System.out.print("Enter # number of Times Compounded per year: ");
		int timesCompounded = scanner.nextInt();

		// Years 
		System.out.print("Enter # number of Years: ");
		int years = scanner.nextInt();

		// Total Amount at the end
		double amount = principle * Math.pow(1 + rate/timesCompounded, timesCompounded*years);
		System.out.printf("Total Amount: $%,.2f", amount);

		scanner.close();
	}
}
