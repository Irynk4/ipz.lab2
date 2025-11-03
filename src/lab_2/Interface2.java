package lab_2;

/**
 * An interface named Interface2 that extends another interface, {@link Interface3}.
 * <p>
 * This means any class that implements {@code Interface2} must provide
 * an implementation for {@code method2()} (defined here) as well as any
 * abstract methods defined in {@link Interface3}.
 * </p>
 * <p>
 * This interface is implemented by {@link Class2}.
 * </p>
 *
 * @see Interface3
 * @see Class2
 */
public interface Interface2 extends Interface3 {

    /**
     * An abstract method that must be implemented by any concrete class
     * that implements this interface (e.g., {@link Class2}).
     */
    void method2();
}