import java.util.Random;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter N: ");
        int n = scanner.nextInt();
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = random.nextInt(20) - 10;
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        System.out.print("Enter row index: ");
        int row = scanner.nextInt();
        System.out.print("Enter col index: ");
        int col = scanner.nextInt();

        if (row < 0 || row >= n || col < 0 || col >= n) {
            System.out.println("Error index");
            return;
        }

        int[][] subMatrix = getSubMatrix(matrix, row, col);
        long minor = calculateDeterminant(subMatrix);
        System.out.println("Minor: " + minor);
    }

    public static long calculateDeterminant(int[][] mat) {
        int n = mat.length;
        if (n == 1) return mat[0][0];
        if (n == 2) return (long) mat[0][0] * mat[1][1] - (long) mat[0][1] * mat[1][0];

        long det = 0;
        for (int c = 0; c < n; c++) {
            int sign = (c % 2 == 0) ? 1 : -1;
            det += sign * mat[0][c] * calculateDeterminant(getSubMatrix(mat, 0, c));
        }
        return det;
    }

    public static int[][] getSubMatrix(int[][] mat, int removeRow, int removeCol) {
        int n = mat.length;
        int[][] temp = new int[n - 1][n - 1];
        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == removeRow) continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == removeCol) continue;
                temp[r][c] = mat[i][j];
                c++;
            }
            r++;
        }
        return temp;
    }
}