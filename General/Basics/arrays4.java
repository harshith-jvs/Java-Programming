import java.util.Arrays;

public class arrays4{
	public static void main(String[] args){

		// 2D ARRAYS

		String[] fruits = {"apple", "banana", "orange"};
		String[] vegetables = {"potato", "onion", "tomato"};
		String[] meats = {"chicken", "lamb", "pork"};

		String[][] groceries = {fruits, vegetables, meats};

		/* the above can also be written as
		Strings[][] = { {"apple", "banana", "orange"},
						{"potato", "onion", "tomato"},
						{"chicken", "lamb", "pork"}}; */


		// replacing the elements
		// [row][column]
		groceries[0][0] = "pineapple";

		for(String[] foods : groceries){
			for(String food : foods){
				System.out.print(food + " "); }
		System.out.println(" "); }

	}
}