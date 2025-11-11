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


---------------------------------------------------------------------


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


-------------------------------------------------------------------




// Which integer between 1 and 10000 has the largest number of divisors, and how many
// divisors does it have? Write a program to find the answers and print out the results. It is
// possible that several integers in this range have the same, maximum number of divisors.
// Your program only has to print out one of them.
// Now write a program that uses multiple threads to solve the same problem, but for the
// range 1 to 100000. By using threads, your program will take less time to do the
// computation when it is run on a multiprocessor computer. At the end of the program,
// output the elapsed time, the integer that has the largest number of divisors, and the
// number of divisors that it has. For this exercise, you should simply divide up the problem
// into parts and create one thread to do each part.

// File: MaxDivisorsSingleThread.java
public class MaxDivisorsSingleThread {
    public static int countDivisors(int n) {
        int count = 0;
        int root = (int) Math.sqrt(n);
        for (int i = 1; i <= root; i++) {
            if (n % i == 0) {
                int other = n / i;
                count += (other == i) ? 1 : 2;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int bestN = 1;
        int bestCount = 1;

        for (int n = 1; n <= 10000; n++) {
            int c = countDivisors(n);
            if (c > bestCount) {
                bestCount = c;
                bestN = n;
            }
        }

        System.out.printf("Between 1 and 10000: integer with max divisors: %d (divisors = %d)%n",
                bestN, bestCount);
    }
}

-----------------------------------------------------------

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


----------------------------------------------------

// Write a Java program to perform a runnable interface, take two threads t1 and t2 and
// fetch the names of the thread using getName() method.
// Expected output:
// Thread names are following:
// Thread A
// Thread B

public class ThreadNamesExample {

    public static void main(String[] args) {
        Runnable r = () -> System.out.println(Thread.currentThread().getName());

        // creating thread
        Thread t1 = new Thread(r, "Thread A");
        Thread t2 = new Thread(r, "Thread B");

        // printing thread names
        System.out.println("Thread names are: ");
        t1.start();
        t2.start();
    }
}
