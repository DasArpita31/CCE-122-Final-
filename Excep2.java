import java.util.Scanner; 

public class Excep2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] num = {10,20,30,40,50};

        try{
            System.out.print("Enter an index(0 to 4):");
            int index = input.nextInt();

            System.out.println("Element at index "+index+" is: "+num[index]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Error:Invalid index!Please enter an index between 0 to 4.");
        }
        System.out.println("Program countinues normally...");
    }  
}
