class myRunnable implements Runnable{
    private String threadName;

    myRunnable(String name) {
        this.threadName = name;
    }
 @Override
    public void run() {
        int sum = 0;
        for (int x = 0; x < 10; x++) {
            sum += x;
            System.out.println("Thread : " + threadName + " - value : " + x);
        }
        System.out.println("Thread : " + threadName + " - Sum : " + sum);
    }
}
public class Multithreading2{
    public static void main(String[] args) {
        Thread t1 = new Thread(new myRunnable("A"));
        Thread t2 = new Thread(new myRunnable("B"));
        Thread t3 = new Thread(new myRunnable("C"));

        t1.start();
        t2.start();
        t3.start();
    }
}