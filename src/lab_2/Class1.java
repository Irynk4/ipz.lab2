package lab_2;

/**
 * Represents a concrete implementation of the {@link Interface1}.
 * <p>
 * This class provides a basic example of implementing an interface.
 * It also contains a private, self-referential field, though its
 * specific purpose (like in a Singleton or Composite pattern)
 * is not demonstrated here.
 */
public class Class1 implements Interface1 {

    /**
     * A private field that holds a reference to another instance of Class1.
     */
    private Class1 class1;

    /**
     * Provides the implementation for {@code method1} as defined in the
     * {@link Interface1}.
     * <p>
     * This implementation simply prints a message to the standard output
     * identifying itself.
     */
    @Override
    public void method1() {
        System.out.println("Class1:method1");
    }

    /**
     * An additional method provided by Class1.
     * <p>
     * This implementation prints a message to the standard output
     * identifying itself.
     * (Note: If this method is also defined in {@code Interface1},
     * it should also have the @Override annotation).
     */
    public void method3() {
        System.out.println("Class1:method3");
    }
}