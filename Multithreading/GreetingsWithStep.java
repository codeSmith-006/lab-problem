// Add a step method in the welcome thread of question 3 to delay its execution for 200ms.

// File: GreetingsWithStep.java
public class GreetingsWithStep {
    static class GoodMorning implements Runnable {
        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Good morning");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    static class Welcome implements Runnable {
        // step method to delay 200ms
        public void step() {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Welcome");
                step(); // use the method to delay
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new GoodMorning(), "GoodMorningThread");
        Thread t2 = new Thread(new Welcome(), "WelcomeThread");

        t1.start();
        t2.start();

        // demo runtime
        Thread.sleep(2000);
        t1.interrupt();
        t2.interrupt();
        t1.join();
        t2.join();
        System.out.println("Demo finished.");
    }
}
