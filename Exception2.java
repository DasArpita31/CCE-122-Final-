import java.util.Scanner;

public class Exception2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
            System.out.print("Enter a real number:");
            try{
                double num = input.nextDouble();
                if(num<0){
                    System.out.println("Cannot compute the square root of a negative number.");
                }
                else{
                    double sqrt = Math.sqrt(num);
                    System.out.println("The square root of "+num+" is "+sqrt);
                }
            }
            catch(java.util.InputMismatchException e){
                System.out.println("Error: Invalid input.Please enter a valid real number");
            }
        input.close();
    }  
}
