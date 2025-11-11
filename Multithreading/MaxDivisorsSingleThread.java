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
