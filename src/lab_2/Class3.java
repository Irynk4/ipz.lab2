package lab_2;

/**
 * The Class3 class, which implements the {@link Interface3} interface.
 * <p>
 * This class serves as a base (parent) class for {@link Class2}
 * (as seen in the previous code snippet) and also demonstrates composition
 * by holding a reference to {@link Class1}.
 * </p>
 *
 * @see Interface3
 * @see Class1
 * @see Class2
 */
public class Class3 implements Interface3 {

    /**
     * A private field holding a reference to an object of type {@link Class1}.
     * This is an example of composition (a "has-a" relationship).
     */
    private Class1 class1;


    /**
     * Implementation of the method3, as required by the {@link Interface3} interface.
     * <p>
     * This method will be inherited by any subclasses of {@code Class3},
     * such as {@code Class2}, which can then choose to use or override it.
     * </p>
     * <p>Prints the message "Class3:method3" to the console.</p>
     */
    @Override // Annotation to confirm this method is from the interface
    public void method3() {
        System.out.println("Class3:method3");
    }
}