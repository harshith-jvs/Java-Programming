public class methods1{
	public static void main(String[] args){

	// Methods are also known as Functions

	String firstName = "Harshith";
	String lastName = "JVS";
	String fullName = getFullName(firstName, lastName);
	System.out.println(fullName);

	int number = 4;
	System.out.println(square(number));

	}

	// Method to get the full name
	static String getFullName(String fname, String lname){
		return fname + ' ' + lname;
	}

	// Method to get the square of a number
	static double square(int number){
		return number * number;
	}

	// Method for happy birthday song 
	static void happyBirthday(){
		System.out.println("Happy Birthday To You......");
		System.out.println("May God belss you....");
	}

}