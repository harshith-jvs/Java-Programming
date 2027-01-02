import java.util.Scanner;

public class input{
	
	public static void main(String[] args){

		// Creating a scanner object with the Scanner class
		Scanner scanner = new Scanner(System.in);

		// This will read full name even if there is a space
		// If you want to skip after the space use scanner.next();
		System.out.print("Enter Your Name:");
		String name = scanner.nextLine();

		// Taking integer as an input
		System.out.print("Enter Your Age: ");
		int age = scanner.nextInt();

		// Taking floating number as an input
		System.out.print("Enter Your GPA: ");
		double gpa = scanner.nextDouble();

		// Taking boolean as an input
		System.out.print("Are you a student ? (true/flase): ");
		boolean isStudent = scanner.nextBoolean();

		// Printing all the taken inputs from the user
		System.out.println();
		System.out.println("Welcome, " + name);
		System.out.println("Your age is " + age);
		System.out.println("Your GPA is " + gpa);
		System.out.println("Student: " + isStudent);

		scanner.close();
	}
}


/*	COMMON ISSUES

when you accept the integer or double first and go for string,
then the program will now work as intended.

so use scanner.nextLine(); after taking the integer as input,
and then continue with the code to take string as input.

*/