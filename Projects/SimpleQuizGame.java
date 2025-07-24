// Simple Quiz Game

import java.util.Scanner;

public class project6{
	public static void main(String[] args){

		Scanner scanner = new Scanner(System.in);

		// Questions
		String[] questions= {"What is the purpose of a router ?",
							"In which year did facebook lanuched ?",
							"Who is the father of computers ?"};

		// Options
		String[][] options = {{"1) Access the web", "2) Access the internet",  "3) Storing Files"},
							  {"1) 2000", "2) 2002", "3) 2004"},
							  {"1) Charles Babbage", "2) Alan Turing", "3) Bill Gates"}};

		// Answers
		int answers[] = {2, 3, 1};

		int score = 0;
		int guess;

		// Welcome message
		System.out.println("-----------------------------");
		System.out.println("   Welcome to Quiz Game");
		System.out.println("-----------------------------");

		for(int i = 0; i < questions.length; i++){
			System.out.println(questions[i]);
			for(String option : options[i]){
				System.out.println(option); }
			System.out.print("Enter the Option: ");
			guess =  scanner.nextInt();

			System.out.println("-----------------------------");
			if(guess == answers[i]){
				score += 1;
				System.out.println("\t  Correct!");}
			else {
				System.out.println("\t   Wrong!");}
			System.out.println("-----------------------------");
		}

		System.out.printf("""
                            ╔══════════════════╗
                            ║     Score: %d     ║
                            ╚══════════════════╝
                         \n""", score);

		scanner.close();
	}
}
