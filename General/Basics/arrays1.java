import java.util.Arrays;

public class arrays1{
	public static void main(String[] args){


		String[] fruits = {"apple", "banana", "orange", "cherries"};
		System.out.println(fruits[1]);

		fruits[1] = "pineapple";
		System.out.println(fruits[1]);

		int len = fruits.length;
		System.out.println(len);

		for(int i = 0; i < fruits.length; i++){
			System.out.println(fruits[i]); }

		System.out.println("\n");



		// For more functionalities
		// import java.util.Arrays;

		Arrays.sort(fruits);

		// enhanced for loops
		for(String fruit: fruits){
			System.out.println(fruit);
		}


		// this will replace all the elements in fruits with coconut
		// Arrays.fill(fruits, "coconut");

	}
}