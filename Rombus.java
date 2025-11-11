import java.util.Scanner;

public class Rombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the number: ");
        int n = sc.nextInt();

        // Upper half
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int s = i; s < n; s++) {
                System.out.print(" ");
            }
            // Print increasing letters
            for (int j = 0; j < i; j++) {
                System.out.print((char) ('A' + j));
            }
            // Print decreasing letters
            for (int j = i - 2; j >= 0; j--) {
                System.out.print((char) ('A' + j));
            }
            System.out.println();
        }

        // Lower half
        for (int i = n - 1; i >= 1; i--) {
            // Print leading spaces
            for (int s = n; s > i; s--) {
                System.out.print(" ");
            }
            // Print increasing letters
            for (int j = 0; j < i; j++) {
                System.out.print((char) ('A' + j));
            }
            // Print decreasing letters
            for (int j = i - 2; j >= 0; j--) {
                System.out.print((char) ('A' + j));
            }
            System.out.println();
        }
    }
}
