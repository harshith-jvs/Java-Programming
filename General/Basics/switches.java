public class switches{
	public static void main(String[] args){

		String day = "Sunday";

		// Normal Switch 
		switch(day){
			case "Monday":
				System.out.println("it's Monday");
				break;
			case "Tuesday":
				System.out.println("it's Tuesday");
				break;
			case "wednesday":
				System.out.println("it's wednesday");
				break;
			case "Thursday":
				System.out.println("it's Thursday");
				break;
			case "Friday":
				System.out.println("it's Last working day");
				break;
			case "Saturday":
				System.out.println("it's a Holiday");
				break;

			case "Sunday":
				System.out.println("it's a Holiday");
				break;

			default:
				System.out.println(day + " not a day");
				break;
		}



		// Enhanced switch 

		switch(day){
			case "Monday" -> System.out.println("it's Monday");
			case "Tuesday" -> System.out.println("it's Tuesday");
			case "wednesday" -> System.out.println("it's wednesday");
			case "Thursday" -> System.out.println("it's Thursday");
			case "Friday" -> System.out.println("it's Last working day");
			case "Saturday" -> System.out.println("it's a Holiday");
			case "Sunday" -> System.out.println("it's a Holiday");

			default -> System.out.println(day + " not a day");
		}



		switch(day){
		 case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" ->
		 	System.out.println("It is a working day");
		 case "Saturday", "Sunday" -> 
		 	System.out.println("It is a Holiday!");
		 default -> System.out.println(day + " not a day!");
		}

		// for multi line code inside a case use {<code>}
	}
}