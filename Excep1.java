import java.util.Scanner;

public class Excep1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try{
            System.out.print("Enter numerator:");
            int numerator=input.nextInt();

            System.out.print("Enter denominator:");
            int denominator=input.nextInt();

            int result=numerator/denominator;

            System.out.println("Result: "+result);
        }
        catch(ArithmeticException e){
            System.out.println("Error:Division by zero is not allowed!");
        }
        System.out.println("Program continues normally....");
    }
}
