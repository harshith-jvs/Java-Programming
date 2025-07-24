// Number Guessing Game

import java.util.Scanner;
import java.util.Random;

public class project3{
	public static void main(String[] args){

		// Creating the objects
		Random random = new Random();
		Scanner scanner = new Scanner(System.in);

		// Declaring the variables 
		int guess;
		int attempts = 0;
		int min = 1;
		int max = 10;
		int randomNumber = random.nextInt(min, max+1);

		System.out.println("Number Guessing Game");
		System.out.printf("Guess the Number between %d-%d\n\n", min, max);


		do {
			System.out.print("Guess the Number: ");
			guess = scanner.nextInt();
			attempts++;

			if(guess > randomNumber){
				System.out.println("TOO HIGH, Try Again!");}
			else if(guess < randomNumber){
				System.out.println("TOO LOW, Try Again!");}
			else {
				System.out.println("\nYou Got it Right!");
				System.out.printf("Number: %d\n", randomNumber);
				System.out.printf("Attempts: %d\n", attempts);}

		}while(guess != randomNumber);


		scanner.close();
	}
}
