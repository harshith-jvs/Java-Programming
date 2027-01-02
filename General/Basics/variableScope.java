public class VariableScope {

    // CLASS VARIABLE (global scope)
    static int number = 3;

    // INSTANCE VARIABLE CLASS
    static class RollNumber {
        int rollNo;

        // Constructor
        RollNumber(int num) {
            rollNo = num;
        }

        // Optional: Override toString for clean output
        public String toString() {
            return "Roll Number: " + rollNo;
        }
    }

    public static void main(String[] args) {

        // PRIORITY: LOCAL > CLASS
        int number = 1; // LOCAL VARIABLE
        System.out.println(number); // prints: 1

        // Call submain method
        submain(); // prints: 3 (class variable)

        // Create objects with roll numbers
        RollNumber rn1 = new RollNumber(4);
        RollNumber rn2 = new RollNumber(5);

        // Print instance variable values
        System.out.println(rn1); // prints: Roll Number: 4
        System.out.println(rn2); // prints: Roll Number: 5
    }

    static void submain() {
        // No local variable here, so refers to class variable
        System.out.println(number); // prints: 3
    }
}
