/*(Order of catch Blocks) Write a program that shows that the order of catch blocks is 
important. If you try to catch a superclass exception type before a subclass type, the 
compiler should generate errors.  */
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

public class Exception12 {
    public static void main(String[] args) {
        try {
            // Uncomment one of these to throw an exception
            // throw new ExceptionA("This is ExceptionA");
            throw new ExceptionB("This is ExceptionB");
        }
        // Correct order: subclass first, superclass later
        catch (ExceptionB e) {  
            System.out.println("Caught ExceptionB: " + e.getMessage());
        }
        catch (ExceptionA e) {  
            System.out.println("Caught ExceptionA: " + e.getMessage());
        }
        catch (Exception e) {  
            System.out.println("Caught Exception: " + e.getMessage());
        }

        /*
        // WRONG ORDER - will give compile-time error
        // catch (Exception e) { }
        // catch (ExceptionA e) { } 
        // catch (ExceptionB e) { } 
        */
    }
}
