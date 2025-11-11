// ‘Write a Java program to create and display unique five-digit number using 1, 2, 3, 4.5,
// Also count how many five-digit unique numbers are there,

public class UniqueFiveDigitNumbers {
    public static void main(String[] args) {
        int count = 0; // To count total unique numbers

        // Nested loops to generate all 5-digit combinations
        for (int a = 1; a <= 5; a++) {
            for (int b = 1; b <= 5; b++) {
                for (int c = 1; c <= 5; c++) {
                    for (int d = 1; d <= 5; d++) {
                        for (int e = 1; e <= 5; e++) {

                            // Ensure all digits are unique
                            if (a != b && a != c && a != d && a != e &&
                                b != c && b != d && b != e &&
                                c != d && c != e &&
                                d != e) {

                                // Display the number
                                System.out.println("" + a + b + c + d + e);
                                count++;
                            }
                        }
                    }
                }
            }
        }

        // Display total count
        System.out.println("Total unique 5-digit numbers = " + count);
    }
}
