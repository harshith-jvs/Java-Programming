import java.util.Scanner;

public class arrays3{
	public static void main(String[] args){

		Scanner scanner = new Scanner(System.in);

		String[] fruits = {"apple", "banana", "orange", "cherries"};
		String target = "orange";
		boolean isFound = false;

		for(int i = 0; i < fruits.length; i++){
			// if(target == fruits[i]) -> this will check for memory addresses (always not true)
			// but the upper method is used for numbers, reason is at the end of the file
			if(fruits[i].equals(target)){
				System.out.println("target found!");
				isFound = true;
				break; }// no need to check the remaining items
		}

		if(!isFound){
			System.out.println("target not found!"); }

		scanner.close();

	}
}

/*
	The above mentioned situation happens because,
	in java int, float, double, boolean, char  -> primitive (value is loaded)
			strings, arrays, objects   -> reference (memory address is loaded)
*/