// Thread to print "Good morning"
class GoodMorningThread extends Thread {
    public void run() {
        while (true) {
            System.out.println("Good morning");
            try {
                Thread.sleep(1000); // wait 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Thread to print "Welcome" with step delay
class WelcomeThread extends Thread {

    // Step method to delay execution
    void step() {
        try {
            Thread.sleep(200); // delay for 200ms
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void run() {
        while (true) {
            System.out.println("Welcome");
            step(); // call step method to delay
        }
    }
}

public class Multithreading4 {
    public static void main(String[] args) {
        GoodMorningThread t1 = new GoodMorningThread();
        WelcomeThread t2 = new WelcomeThread();
        
        t1.start(); // start first thread
        t2.start(); // start second thread
    }
}
