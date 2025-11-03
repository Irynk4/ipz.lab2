package lab_2;

/**
 * The Class2 class, which demonstrates inheritance and interface implementation.
 * <p>This class extends {@link Class3} and implements the {@link Interface2} interface.
 * It also contains a reference to {@link Interface1} (composition).</p>
 *
 * @see Class3
 * @see Interface2
 * @see Interface1
 */
public class Class2 extends Class3 implements Interface2 {

    /**
     * A reference to an object that implements Interface1.
     * Demonstrates the principle of composition (a "has-a" relationship).
     */
    Interface1 interface1;

    /**
     * Implementation of method2.
     * This method is required by the {@link Interface2} interface.
     * <p>Prints the message "Class2:method2" to the console.</p>
     */
    @Override // Confirms this method is from the Interface2
    public void method2() {
        System.out.println("Class2:method2");
    }

    /**
     * Implementation of method3.
     * This method **overrides** the implementation from the parent class {@link Class3}
     * and also satisfies the requirement from {@link Interface2} (which
     * inherits the method from {@link Interface3}).
     * <p>Prints the message "Class2:method3" to the console.</p>
     */
    @Override // Confirms this overrides the method from Class3
    public void method3() {
        System.out.println("Class2:method3");
    }
}