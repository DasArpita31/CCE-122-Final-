/* (Catching Exceptions Using Class Exception) Write a program that demonstrates how 
various exceptions are caught with catch (Exception exception ) This time, define classes 
ExceptionA (which inherits from class Exception) and ExceptionB (which inherits from 
class ExceptionA). In your program, create try blocks that throw exceptions of types 
ExceptionA, ExceptionB, NullPointerException and IOException. All exceptions should 
be caught with catch blocks specifying type Exception. */
import java.io.IOException;

// Custom exceptions
class ExceptionA extends Exception {
    ExceptionA(String message) {
        super(message);
    }
}

class ExceptionB extends ExceptionA {
    ExceptionB(String message) {
        super(message);
    }
}

public class Exception11 {
    public static void main(String[] args) {
        // Example 1: ExceptionA
        try {
            throw new ExceptionA("This is ExceptionA");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Example 2: ExceptionB
        try {
            throw new ExceptionB("This is ExceptionB");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Example 3: NullPointerException
        try {
            throw new NullPointerException("This is NullPointerException");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Example 4: IOException
        try {
            throw new IOException("This is IOException");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
