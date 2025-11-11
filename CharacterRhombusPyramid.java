// bo ‘Write a Java program to display the following character fA
// | rhombus structure. ABCER
// ABCDCBA
// ) ABCDEDCBA
// Input the number: 7 ABCDEFEDCEA
// Expected ABCDEFGFEDCEA
// ABCDEFEDCBA
// ABCDEDCBA
// Test Data ge
// Output : en
// | a
// J


import java.util.Scanner;

public class CharacterRhombusPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number (e.g., 7)
        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        // 🔹 Upper half of the rhombus (including the middle line)
        for (int i = 1; i <= n; i++) {

            // Print leading spaces to center-align
            for (int space = i; space < n; space++) {
                System.out.print(" ");
            }

            // Print increasing characters (A to current letter)
            for (int j = 1; j <= i; j++) {
                System.out.print((char) ('A' + j - 1));
            }

            // Print decreasing characters
            for (int j = i - 1; j >= 1; j--) {
                System.out.print((char) ('A' + j - 1));
            }

            System.out.println(); // Next line
        }

        // 🔹 Lower half of the rhombus
        for (int i = n - 1; i >= 1; i--) {

            // Print leading spaces
            for (int space = n; space > i; space--) {
                System.out.print(" ");
            }

            // Print increasing characters (A to current letter)
            for (int j = 1; j <= i; j++) {
                System.out.print((char) ('A' + j - 1));
            }

            // Print decreasing characters
            for (int j = i - 1; j >= 1; j--) {
                System.out.print((char) ('A' + j - 1));
            }

            System.out.println(); // Next line
        }

        sc.close();
    }
}
