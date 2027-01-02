public class forloops{
	public static void main(String[] args) throws InterruptedException{

		int number = 5;

		for(int i = number; i > 0; i--){
			System.out.println(i);
			Thread.sleep(1000);
		}

		System.out.println("\nHappy NewYear!");

	}
}