// Thread to print "Good morning"
class GoodMorningThread extends Thread {
    public void run() {
        while (true) { // infinite loop
            System.out.println("Good morning");
            try {
                Thread.sleep(1000); // wait 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Thread to print "Welcome"
class WelcomeThread extends Thread {
    public void run() {
        while (true) { // infinite loop
            System.out.println("Welcome");
            try {
                Thread.sleep(1000); // wait 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Multithreading3 {
    public static void main(String[] args) {
        GoodMorningThread t1 = new GoodMorningThread();
        WelcomeThread t2 = new WelcomeThread();
        
        t1.start(); // start first thread
        t2.start(); // start second thread
    }
}
