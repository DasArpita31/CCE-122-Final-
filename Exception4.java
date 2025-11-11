public class Exception4 {

    // Method that throws an exception if the number is odd
    public static void checkNumber(int number) throws Exception {
        if (number % 2 != 0) {  // if number is odd
            throw new Exception("The number " + number + " is odd!");
        } else {  // if number is even
            System.out.println("The number " + number + " is even.");
        }
    }

    public static void main(String[] args) {
        int[] numbers = {7, 8};  // example numbers

        for (int num : numbers) {
            try {
                checkNumber(num);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
