/*  (Catching Exceptions Using Outer Scopes) Write a program showing that a method with 
its own try block does not have to catch every possible error generated within the try. 
Some exceptions can slip through to, and be handled in, other scopes.*/
class Exception15 {

    // Method with its own try block
    static void innerMethod() throws Exception {
        try {
            System.out.println("Inside innerMethod");
            // Throwing an exception
            throw new Exception("Exception from innerMethod");
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException in innerMethod");
        }
        // Note: Exception is not caught here, so it will slip out
    }

    public static void main(String[] args) {
        try {
            innerMethod();  // Call method
        } catch (Exception e) { // Outer scope catches it
            System.out.println("Caught in main: " + e.getMessage());
        }
    }
}
