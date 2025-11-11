// Write a program to print "Good morning" and "Welcome" continuously on the screen in
// Java using threads.

// File: GreetingsContinuously.java
public class GreetingsContinuously {
    static class GoodMorning implements Runnable {
        @Override
        public void run() {
            while (true) {
                System.out.println("Good morning");
                try {
                    Thread.sleep(100); // small pause to avoid spamming too fast
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    static class Welcome implements Runnable {
        @Override
        public void run() {
            while (true) {
                System.out.println("Welcome");
                try {
                    Thread.sleep(100); // small pause
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new GoodMorning(), "GoodMorningThread");
        Thread t2 = new Thread(new Welcome(), "WelcomeThread");

        t1.start();
        t2.start();

        // Run for a short while then stop for demo purposes:
        Thread.sleep(2000);
        t1.interrupt();
        t2.interrupt();
        t1.join();
        t2.join();
        System.out.println("Demo finished.");
    }
}
