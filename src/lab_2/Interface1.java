package lab_2;

/**
 * An interface named Interface1 that extends another interface, {@link Interface3}.
 * <p>
 * This means any class that implements {@code Interface1} must provide
 * an implementation for both {@code method1()} (defined here) and any
 * abstract methods defined in {@link Interface3}.
 * </p>
 *
 * @see Interface3
 * @see Class2 (which uses this interface via composition)
 */
public interface Interface1 extends Interface3 {

    /**
     * An abstract method that must be implemented by any concrete class
     * that implements this interface.
     */
    void method1();
}