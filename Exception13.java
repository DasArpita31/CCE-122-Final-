/* (Constructor Failure) Write a program that shows a constructor passing information 
about constructor failure to an exception handler. Define class SomeClass, which throws 
an Exception in the constructor. Your program should try to create an object of type 
SomeClass and catch the exception that’s thrown from the constructor. */
class SomeClass {
    SomeClass() throws Exception {
        // Simulate constructor failure
        throw new Exception("Constructor failed!");
    }
}

public class Exception13 {
    public static void main(String[] args) {
        try {
            // Attempt to create object
            SomeClass obj = new SomeClass();
        } catch (Exception e) {
            // Handle the exception thrown by constructor
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}
