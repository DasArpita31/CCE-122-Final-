import java.util.Scanner;

public class Numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];
        
        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;
        int equalCount = 0;

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();

            // Count positive, negative, zero
            if (numbers[i] > 0) positiveCount++;
            else if (numbers[i] < 0) negativeCount++;
            else zeroCount++;
        }

        // Count equal numbers
        for (int i = 0; i < 5; i++) {
            for (int j = i + 1; j < 5; j++) {
                if (numbers[i] == numbers[j]) {
                    equalCount++;
                }
            }
        }

        System.out.println("Number of positive numbers: " + positiveCount);
        System.out.println("Number of negative numbers: " + negativeCount);
        System.out.println("Number of zeros: " + zeroCount);
        System.out.println("Number of equal numbers: " + equalCount);
        
        sc.close();
    }
}
