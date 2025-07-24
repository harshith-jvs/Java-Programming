
// Slot Machine

import java.util.Scanner;
import java.util.Random;

public class project7{
	public static void main(String[] args){

		// Scanner Object
		Scanner scanner = new Scanner(System.in);

		// Variables
		int balance = 100;
		int bet;
		int payOut;
		String playAgain;
		String[] items;

		// Welcome Message
		System.out.println("--------------------------");
		System.out.println("  Welcome to Java Slots");
		System.out.println("--------------------------");

		// Main Loop 
		while(balance > 0){

			// Taking the bet amount
			System.out.println("Current Balance: $" + balance);
			System.out.print("Current Bet: ");
			bet = scanner.nextInt();
			scanner.nextLine(); // to remove the extra whitespace

			// Playing if the bet is greater than 0
			if(bet > balance){
				System.out.println("⚠️ INSUFFICIENT FUNDS!");
				continue;}
			else if(bet <= 0){
				System.out.println("⚠️ Bet muts be greater than Zero!");
				continue;}
			else{
				balance -= bet;}

			// Spinning the items
			System.out.println("🟢 Spinning.....");

			// Printing the items he got
			items = spinItems();
			printRow(items);

			// Getting the payout
			payOut = getPayout(items, bet);

			if(payOut > 0){
				System.out.println("🌟 You Won $" + payOut);
				balance += payOut;}
			else{
				System.out.println("🔴 Sorry, You lost!");}

			// Message if user want to continue or not
			System.out.println("--------------------------");
			System.out.print("Do you Want to play Again? (Y/N): ");
			playAgain = scanner.nextLine().toUpperCase();
	
			if(!playAgain.equals("Y")){
				break; }

		} // main loop end

		// Ending the code if user want to exit
		System.out.println("Final Balance: $" + balance);
		System.out.println("--------------------------");
		System.out.println("        GAME OVER         ");
		System.out.println("--------------------------");

		scanner.close();
	}


	// Method to generate the random items 
	static String[] spinItems(){

		String[] symbols = {"🍉", "🔔", "🍾", "🎱", "🎲"};
		String[] row = new String[3];
		Random random = new Random();

		for(int i = 0; i < 3; i++){
			row[i] = symbols[random.nextInt(symbols.length)];}

		return row;
	}


	// Method to print the items in a nice format
	static void printRow(String[] row){
		System.out.println(		"╔══════════════╗");
		System.out.println("  " + String.join(" | ", row));
		System.out.println(		"╚══════════════╝");
	}


	// Method to get the Payout
	static int getPayout(String[] row, int bet){
		if(row[0].equals(row[1]) && row[1].equals(row[2])){
			return switch(row[0]){
				case "🍉" -> bet * 3;
				case "🔔" -> bet * 4;
				case "🎲" -> bet * 5;
				case "🎱" -> bet * 8;
				case "🍾" -> bet * 15;
				default -> 0; }; }

		else if(row[0].equals(row[1])){
			return switch(row[0]){
				case "🍉" -> bet * 1;
				case "🔔" -> bet * 2;
				case "🎲" -> bet * 3;
				case "🎱" -> bet * 5;
				case "🍾" -> bet * 8;
				default -> 0; }; }

		else if(row[1].equals(row[2])){
			return switch(row[1]){
				case "🍉" -> bet * 1;
				case "🔔" -> bet * 2;
				case "🎲" -> bet * 3;
				case "🎱" -> bet * 5;
				case "🍾" -> bet * 8;
				default -> 0; }; }
        
        else if(row[0].equals(row[2])){
			return switch(row[0]){
				case "🍉" -> bet * 1;
				case "🔔" -> bet * 2;
				case "🎲" -> bet * 3;
				case "🎱" -> bet * 5;
				case "🍾" -> bet * 8;
				default -> 0; }; }

		return 0;
	}

}
