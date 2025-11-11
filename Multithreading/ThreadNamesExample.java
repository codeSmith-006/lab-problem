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