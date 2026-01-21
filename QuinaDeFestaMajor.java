import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class QuinaDeFestaMajor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashSet<Integer> quina = new HashSet();
        for (int i = 0; i <= 100; i++) {
            quina.add(i);
        }
        String[] dni = new String[4];
        int[][] boleto = new int[4][4];
        for (int i = 0; i < dni.length; i++) {
            dni[i] = sc.nextLine();
            for (int j = 0; j < 4; j++) {
                boleto[i][j] = sc.nextInt();
            }
            sc.nextLine();
        }
        boolean guanyador = false;

        System.out.println(quina);
        System.out.println(Arrays.toString(dni));
        System.out.println(Arrays.deepToString(boleto));
    }
}
