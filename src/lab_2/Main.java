package lab_2;

/**
 * Main class to demonstrate the interaction between the classes and interfaces
 * in the {@code lab_2} package.
 * <p>
 * This class serves as the entry point of the application. It instantiates
 * {@link Class1}, {@link Class2}, and {@link Class3} and invokes their methods
 * to show the results of inheritance and interface implementation.
 * </p>
 *
 * @see Class1
 * @see Class2
 * @see Class3
 */
public class Main {

    /**
     * The main entry point for the application.
     * <p>
     * It creates one instance of each primary class and calls their methods
     * to demonstrate their behavior.
     * </p>
     *
     * @param args Command line arguments (not used in this example).
     */
    public static void main(String[] args) {

        // --- Assumptions from previous files ---
        // 1. Class1 implements Interface1 (which extends Interface3).
        // 2. Class2 extends Class3 and implements Interface2 (which extends Interface3).
        // 3. Class3 implements Interface3.

        // --- Object Instantiation ---

        // Assuming Class1 has a public default constructor and implements Interface1
        Class1 class1 = new Class1();

        // Class2 instance
        Class2 class2 = new Class2();

        // Class3 instance
        Class3 class3 = new Class3();


        // --- Method Execution ---

        System.out.println("--- Calling methods on Class1 instance ---");
        class1.method1(); // Should be from Class1's implementation of Interface1
        class1.method3(); // Should be from Class1's implementation of Interface3

        System.out.println("\n--- Calling methods on Class2 instance ---");
        class2.method2(); // From Class2's implementation of Interface2
        class2.method3(); // This is the overridden method from Class2,
        // NOT the one from Class3.
        // Output will be "Class2:method3"

        System.out.println("\n--- Calling methods on Class3 instance ---");
        class3.method3(); // This is the base method from Class3.
        // Output will be "Class3:method3"
    }
}