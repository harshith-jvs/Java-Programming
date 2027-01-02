import java.util.Scanner;

public class arrays2{
	public static void main(String[] args){

		Scanner scanner = new Scanner(System.in);

		// creating an empty array with length 3
		String[] foods;

		System.out.print("Enter the Number of Foods: ");
		int size = scanner.nextInt();
		scanner.nextLine(); // removes the white space

		foods = new String[size];

		for(int i = 0; i < foods.length; i++){
			System.out.printf("Enter the Food %d: ", i+1);
			foods[i] = scanner.nextLine();
		}


		for(String food : foods){
			System.out.println(food);
		}

		scanner.close();

	}
}