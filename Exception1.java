public class Exception1 {
    public static void main(String[] args) {
        try{
            int a[]=new int[5];
            a[5]=30/5;
            System.err.println("a[5]="+a[5]);
        }
        catch(ArithmeticException e){
            System.out.println("ArithmeticException occurs : "+e.getMessage());
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException occurs");
        }
        System.out.println("Rest of the code..........");
    }  
}
