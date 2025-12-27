import java.util.Random;

public class Task1 {
    public static void main(String[] args) {
        int levels = 5;
        int[][] pyramid = new int[levels][];
        Random random = new Random();

        for (int i = 0; i < levels; i++) {
            pyramid[i] = new int[i + 1];
            for (int j = 0; j < pyramid[i].length; j++) {
                pyramid[i][j] = random.nextInt(10);
            }
        }

        for (int i = 0; i < pyramid.length; i++) {
            for (int j = 0; j < pyramid[i].length; j++) {
                System.out.print(pyramid[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        for (int i = pyramid.length - 1; i >= 0; i--) {
            for (int j = 0; j < pyramid[i].length; j++) {
                System.out.print(pyramid[i][j] + " ");
            }
            System.out.println();
        }
    }
}