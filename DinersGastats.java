import java.util.ArrayList;
import java.util.Scanner;

public class DinersGastats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> aL = new ArrayList<Integer>();
        int diners = 0;
        while (true){
            diners = sc.nextInt();
            if (diners == -1) {
                break;
            }
            aL.add(diners);
        }
        int suma = 0;
        for (int q : aL) {
            suma += q;
        }
        int mitjana = suma / aL.size();
        System.out.println(mitjana);
    }
}
