public class operators{
	public static void main(String[] args){

	// &&	=	AND
	// ||	=	OR
	// !	=	NOT

	double temp = 40;
	boolean isCloudy = true;

	if(temp >= 15 && temp <= 28){
		System.out.println("The Weather is Excellent!"); }
	else if(temp > 28 && temp < 36 && isCloudy){
		System.out.println("The Weather is Okay!"); }
	else {System.out.println("The Weather is Not Good!"); }
	}
}
