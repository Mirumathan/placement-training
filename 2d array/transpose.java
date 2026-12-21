import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] a = new int[2][3];
        int[][] transpose = new int[3][2];

        System.out.println("Enter matrix:");

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 3; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Transpose
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 3; j++) {
                transpose[j][i] = a[i][j];
            }
        }

        System.out.println("Transpose Matrix:");

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 2; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
}