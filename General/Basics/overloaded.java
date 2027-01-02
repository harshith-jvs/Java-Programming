public class overloaded{
	public static void main(String[] args){

		// methods can share the same name but they must have different parameters

		System.out.println(bakePizza("Flat Bread"));
		System.out.println(bakePizza("Flat Bread", "Mozarella"));
		System.out.println(bakePizza("Flat Bread", "Mozarella", "Pepperoni"));

	}

	// only takes the type of bread
	static String bakePizza(String bread){
		return bread + " " + "Pizza";
	}

	// takes the type of bread and cheese
	static String bakePizza(String bread, String cheese){
		return cheese + " " + bread + " " + "Pizza"; 
	}

	// takes the type os bread, cheese, toppings
	static String bakePizza(String bread, String cheese, String toppings){
		return toppings + " " + cheese + " " + bread + " " + "Pizza";
	}

}