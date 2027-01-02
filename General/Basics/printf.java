public class printf {
	public static void main(String[] args){

	// printf() = used for formatting the ouput as required 
	// syntax   = %[flag][width][.precision][specifier-character]

	String name = "Harshith";
	char initial = 'J';
	int age = 18;
	double height = 172.3;
	boolean isStudent = true;

	System.out.printf("Welcome, %s.%c \n", name, initial);
	System.out.printf("You are %d Years old!\n", age);
	System.out.printf("You are %.2fcm tall!\n", height);
	System.out.printf("Student: %b\n\n", isStudent);

	// [flag]
	/*
		+ = show + sign inforn of the output number (%+.2f, +25.00)
		, = to group thousands place (%,.2f, 100,000.00)
		( = if the number is negative then (number) {%(.2f, (34.33)}
		space = if number is + preceeded by space, if - preceeded by - (% .2f,  22, -45)
	*/


	// [width]
	/*
		0 = used to pad the numbers of different length (%03d, 003)
		number = padding with sapce to right (%3d,   3)
		negative number = padding with space to left (%-3d, 3   )
	*/

	}
}