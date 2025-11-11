import java.util.Scanner;

public class BooleanSearch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the key:");
        int key = sc.nextInt();
        System.out.println("Input number of index:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean found = false;
        int start = 0;
        int end = n - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (arr[mid] == key) {
            System.out.println("index :" + mid);
            found = true;
            break;
            }
            else if (arr[mid]>key){
                end=mid-1;
            }
            else{
                start=mid+1;
            }

        }
        if (!found){
            System.out.println("Not Found");
        }

    }

}
