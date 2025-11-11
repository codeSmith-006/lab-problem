// You need to run this following simple program with at least three threads (name those
// threads as A,B,C....), and find the output.
// i. Initialize a variable sum = 0
// ii. Run a for loop for 10 times. i.e : for(int x = 0; x < 10; x++) . Add the value x to
// the value sum in each iteration
// iii. Print the thread name, and the value as follows : "Thread : A - value : 45 " in
// each iteration
// iv. Finally Print the sum from each thread as follows : "Thread : A - Sum : 45 "

// File: PerThreadSumExample.java
public class PerThreadSumExample {
    static class SumRunnable implements Runnable {
        private final String name;

        SumRunnable(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            int sum = 0;
            for (int x = 0; x < 10; x++) {
                sum += x;
                // print current value in each iteration
                System.out.printf("Thread : %s - value : %d%n", name, sum);
                try {
                    Thread.sleep(10); // small sleep so outputs interleave visibly
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.printf("Thread : %s - Sum : %d%n", name, sum);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread a = new Thread(new SumRunnable("A"));
        Thread b = new Thread(new SumRunnable("B"));
        Thread c = new Thread(new SumRunnable("C"));

        a.start();
        b.start();
        c.start();

        a.join();
        b.join();
        c.join();
    }
}
