import java.util.Scanner;

public class PascalsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of rows
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        int[][] pascal = new int[n][n];

        // 🔹 Generate Pascal’s Triangle
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i)
                    pascal[i][j] = 1;
                else
                    pascal[i][j] = pascal[i - 1][j - 1] + pascal[i - 1][j];
            }
        }

        // 🔹 Display Pascal’s Triangle (Normal Order)
        System.out.println("\nPascal's Triangle:");
        for (int i = 0; i < n; i++) {
            for (int space = i; space < n; space++)
                System.out.print(" ");
            for (int j = 0; j <= i; j++)
                System.out.print(pascal[i][j] + " ");
            System.out.println();
        }

        // 🔹 Display Pascal’s Triangle (Reverse Order)
        System.out.println("\nPascal's Triangle in Reverse Order:");
        for (int i = n - 1; i >= 0; i--) {
            for (int space = n; space > i; space--)
                System.out.print(" ");
            for (int j = 0; j <= i; j++)
                System.out.print(pascal[i][j] + " ");
            System.out.println();
        }

        sc.close();
    }
}
