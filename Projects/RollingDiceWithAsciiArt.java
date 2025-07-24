// Dice Rolling Program (with ASCII Drawing)


import java.util.Scanner;
import java.util.Random;

public class project5{
	public static void main(String[] args){

		// Creating the objects
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();

		// Declaring the variables
		int numOfDice;
		int total = 0;

		// Scanning for number of dice
		System.out.print("Enter the # of dice to roll: ");
		numOfDice = scanner.nextInt();

		// Main Code  
		if(numOfDice > 0){
			for(int i = 0; i < numOfDice; i++){
				int roll = random.nextInt(1,6+1);
				printDie(roll);
				System.out.println("Rolled: " + roll);
				total += roll;
			}
			System.out.println("------------");
			System.out.println("Total: " + total);
			System.out.println("------------");
		}

		else{
			System.out.println("# of dice must be greater than 0!");
		}

	}

	// Method to print the ASCII art of the Dice
	static void printDie(int roll){

		String die1 = """
				 -------
				|       |
				|   ●   |
				|       |
				 ------- 
	""";

		String die2 = """
				 -------
				| ●     |
				|       |
				|     ● |
				 ------- 
	""";

		String die3 = """
				 -------
				| ●     |
				|   ●   |
				|     ● |
				 ------- 
	""";

		String die4 = """
				 -------
				| ●   ● |
				|       |
				| ●   ● |
				 ------- 
	""";

		String die5 = """
				 -------
				| ●   ● |
				|   ●   |
				| ●   ● |
				 ------- 
	""";

		String die6 = """
				 -------
				| ●   ● |
				| ●   ● |
				| ●   ● |
				 ------- 
	""";

		switch(roll){
			case 1 -> System.out.print(die1);
			case 2 -> System.out.print(die2);
			case 3 -> System.out.print(die3);
			case 4 -> System.out.print(die4);
			case 5 -> System.out.print(die5);
			case 6 -> System.out.print(die6);
			default -> System.out.print("Invalid Roll!");
		}
	}
}
