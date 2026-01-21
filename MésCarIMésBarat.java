import java.util.ArrayList;
import java.util.Scanner;

public class MésCarIMésBarat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> preus = new ArrayList<>();
        ArrayList<String> productes = new ArrayList<>();
        while (true) {
            int preu = sc.nextInt();
            if (preu == -1) {
                break;
            }
            preus.add(preu);
            String producte = sc.next();
            productes.add(producte);
        }

        int Max = 0;
        int Min = 0;
        for (int i = 1; i < preus.size(); i++) {
            if (preus.get(i) > preus.get(Max)) {
                Max = i;
            }
            if (preus.get(i) < preus.get(Min)) {
                Min = i;
            }
        }
        System.out.println(productes.get(Max));
        System.out.println(productes.get(Min));
    }
}
