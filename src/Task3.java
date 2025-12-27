import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 5;
        int[][] matrix = new int[n][n];

        System.out.println("Fill matrix 5x5:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        long det = calculateDeterminant(matrix);
        System.out.println("Determinant: " + det);
    }

    public static long calculateDeterminant(int[][] mat) {
        int n = mat.length;
        if (n == 1) return mat[0][0];
        if (n == 2) return (long) mat[0][0] * mat[1][1] - (long) mat[0][1] * mat[1][0];

        long det = 0;
        for (int col = 0; col < n; col++) {
            int sign = (col % 2 == 0) ? 1 : -1;
            det += sign * mat[0][col] * calculateDeterminant(getSubMatrix(mat, 0, col));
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