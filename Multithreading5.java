class DivisorThread extends Thread {
    private int start, end;
    public int maxDivisors = 0;
    public int numberWithMax = 0;

    DivisorThread(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public void run() {
        for (int i = start; i <= end; i++) {
            int count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) count++;
            }
            if (count > maxDivisors) {
                maxDivisors = count;
                numberWithMax = i;
            }
        }
    }
}

public class Multithreading5{
    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();

        int range = 100000;
        int threadsCount = 4; // you can change based on your CPU cores
        DivisorThread[] threads = new DivisorThread[threadsCount];
        int part = range / threadsCount;

        // Create threads for each range
        for (int i = 0; i < threadsCount; i++) {
            int start = i * part + 1;
            int end = (i == threadsCount - 1) ? range : (i + 1) * part;
            threads[i] = new DivisorThread(start, end);
            threads[i].start();
        }

        // Wait for threads to finish
        for (DivisorThread t : threads) {
            t.join();
        }

        // Find maximum from all threads
        int globalMaxDivisors = 0;
        int globalNumber = 0;
        for (DivisorThread t : threads) {
            if (t.maxDivisors > globalMaxDivisors) {
                globalMaxDivisors = t.maxDivisors;
                globalNumber = t.numberWithMax;
            }
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Number with max divisors: " + globalNumber);
        System.out.println("Number of divisors: " + globalMaxDivisors);
        System.out.println("Elapsed time: " + (endTime - startTime) + " ms");
    }
}
