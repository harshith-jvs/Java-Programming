
public class methods2{
	public static void main(String[] args){

	// VarArgs = variable arguements
	// Arguments = passed into the functions during its call
	// parameters = passed into the funciton during its making

	// java will pack the arguments into an array


	// here we can give any length of numbers
	System.out.println(add(1, 2, 3, 4)); 		

	}

	static int add(int... numbers){

		int total = 0;

		for(int number : numbers){
			total += number; }

		return total;
	}
}