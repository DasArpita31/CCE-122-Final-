public class UniqueNumber {
    public static void main(String[] args) {
        int count = 0;

        // Using 5 nested loops to generate all unique combinations
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                for (int k = 1; k <= 5; k++) {
                    for (int l = 1; l <= 5; l++) {
                        for (int m = 1; m <= 5; m++) {
                            // Check all digits are different
                            if (i != j && i != k && i != l && i != m &&
                                j != k && j != l && j != m &&
                                k != l && k != m &&
                                l != m) {

                                // Display the unique number
                                System.out.println("" + i + j + k + l + m);
                                count++;
                            }
                        }
                    }
                }
            }
        }

        // Total count
        System.out.println("Total unique numbers: " + count);
    }
}
