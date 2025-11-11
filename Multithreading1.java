class MyRunnable implements Runnable {
    public void run() {
        // This method will be executed by each thread
        System.out.println(Thread.currentThread().getName());
    }
}

public class Multithreading1 {
    public static void main(String[] args) {
        // Create Runnable object
        MyRunnable obj = new MyRunnable();

        // Create two threads and assign names
        Thread t1 = new Thread(obj, "Thread A");
        Thread t2 = new Thread(obj, "Thread B");

        System.out.println("Thread names are following:");
        
        // Start both threads
        t1.start();
        t2.start();
    }
}
