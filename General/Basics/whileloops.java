import java.util.Scanner;

public class whileloops{
	public static void main(String[] args){

		Scanner scanner = new Scanner(System.in);

		String response = "";

		while(!response.equals("Q")){
			System.out.println("This is a Game");
			System.out.print("Press 'Q' to Quit: ");
			response = scanner.next().toUpperCase();
		}

		System.out.println("\nYou have Quit the Game!");

		scanner.close();

	}
}