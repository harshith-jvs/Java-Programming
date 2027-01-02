public class strings{
	public static void main(String[] args){

		String name = "Harshith";

		// Length of the string
		int length = name.length();
		System.out.println(length);

		// Character at a given index
		char letter = name.charAt(5);
		System.out.println(letter);

		// Index of a given character
		// First occurance
		int index = name.indexOf("s");
		System.out.println(index);

		// Last index of the character
		// Last occurance 
		int lastIndex = name.lastIndexOf("h");
		System.out.println(lastIndex);

		// Converting into upper and lower case
		name = name.toUpperCase();
		System.out.println(name);

		name = name.toLowerCase();
		System.out.println(name);

		// Trimming the white spaces on left & right
		name = name.trim();
		System.out.println(name);

		// Replace a character in the string
		name = name.replace("h", "f");
		System.out.println(name);

		// Returns a boolean
		System.out.println(name.isEmpty());
		System.out.println(name.contains("f"));
		System.out.println(name.equals("harshith"));
		System.out.println(name.equalsIgnoreCase("Harshith"));
		System.out.println("\n");






		// 										SUBSTRINGS

		String email = "Harshtih@gmail.com";

		/* not automated 
		String username = email.substring(0, 8);
		String domain = email.substring(9);
		*/

		String username = email.substring(0, email.indexOf("@"));
		String domain = email.substring(email.indexOf("@") + 1);

		System.out.println(username);

	}
}