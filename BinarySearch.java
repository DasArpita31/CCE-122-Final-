import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter " + n + " sorted elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Enter element to search: ");
        int key = input.nextInt();

        int start = 0;
        int end = n - 1;
        int index = -1;  // store found index, -1 means not found

        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == key) {
                index = mid;
                break;
            } else if (arr[mid] > key) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        if (index != -1)
            System.out.println(key + " is found at index " + index);
        else
            System.out.println(key + " not found in the array.");

        input.close();
    }
}
