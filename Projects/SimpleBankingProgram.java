// Simple Banking Program 

import java.util.Scanner;

public class project4{
	public static void main(String[] args){

		// Intro code 
		System.out.println("---------------------");
		System.out.println("    OBSIDIAN BANK");
		System.out.println("---------------------");

		System.out.println("\nChoose the Options From Below");
		String options = """
		1) Deposit
		2) WithDraw
		3) Check Balance
		4) Exit
		""";

		// Scanner object
		Scanner scanner = new Scanner(System.in);

		// Varaibles 
		double balance = 0;
		int choice = 0;

		// Main code 
		do{
			System.out.println(options);
			System.out.print("Choice: ");
			choice = scanner.nextInt();

			switch(choice){
				case 1 -> balance = deposit(balance, scanner);
				case 2 -> balance = withDraw(balance,scanner);
				case 3 -> checkBalance(balance);
				case 4 -> System.out.println("Exiting....");
				default -> System.out.println("🔴 Enter a valid Choice!");
			}

			System.out.println("---------------------");
			System.out.println("\n\n");

		}while(choice != 4);

		System.out.println("✅ You have been Exited.");
		System.out.println("""
                            ╔══════════════════╗
                            ║    THANK YOU!    ║
                            ╚══════════════════╝
                         """);

		scanner.close();
	}

	// Method to deposit Money
	static double deposit(double balance, Scanner scanner){
		System.out.print("Enter the Money to Deposit: ");
		double money = scanner.nextDouble();

		if(money > 0){
			balance += money;
			System.out.println("🟢 Deposit Successful!");}
		else{
			System.out.println("🔴 Invalid Amount.");}
		 
		return balance; }


	// Method to with draw the money
	static double withDraw(double balance, Scanner scanner){
		System.out.print("Enter the Money to WithDraw: ");
		double money = scanner.nextDouble();

		if(money <= 0){
			System.out.println("🔴 Invalid Input!");}
		else if(money > balance){
			System.out.println("🔴 Insufficient Balance!");
			System.out.println("⚠️ WithDraw Failed!");}
		else{
			balance -= money;
			System.out.println("🟢 WithDraw Successful!");} 

		return balance; }


	// Method to check balance
	static void checkBalance(double balance){
		System.out.printf("Balance: $%,.2f\n", balance); }
}
