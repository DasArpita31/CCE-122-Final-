/* (Catching Exceptions with Superclasses) Use inheritance to create an exception 
superclass (called ExceptionA) and exception subclasses ExceptionB and ExceptionC, 
where ExceptionB inherits from ExceptionA and ExceptionC inherits from ExceptionB. 
Write a program to demonstrate that the catch block for type ExceptionA catches 
exceptions of types ExceptionB and ExceptionC. 
*/
class ExceptionA extends Exception{
    public ExceptionA(String message){
        super(message);
    }
}
class ExceptionB extends Exception{
    public ExceptionB(String message){
        super(message);
    }
}
class ExceptionC extends Exception{
    public ExceptionC(String message){
        super(message);
    }
}
public class Exception10 {
    public static void main(String[] args) {
        try{
            throw new Exception("Exception C occured");
        }
        catch(Exception e){
            System.out.println("Caught in catch block for ExceptionA:"+e.getMessage());
        }
    }
}
