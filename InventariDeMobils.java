import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class InventariDeMobils {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String,Integer> conjuntMobils = new HashMap<String,Integer>();
        int numero = sc.nextInt();
        while (numero != 5) {
            if (numero == 1) {
                String dni = sc.next();
                int Mobil = sc.nextInt();
                conjuntMobils.put(dni,Mobil);
            }
            if (numero == 2) {
                String dni = sc.next();
                if (conjuntMobils.containsKey(dni)) System.out.println("El dni " + dni + " te el mobil " + conjuntMobils.get(dni));
                else System.out.println("No existeix aquest dni");
            }
            if (numero == 3) {
                String dni = sc.next();
                if (conjuntMobils.containsKey(dni)) {
                    conjuntMobils.remove(dni);
                    System.out.println("El mobil amb el dni "+ dni +" es eliminat");
                } else {
                    System.out.println("No existeix aquest dni");
                }
            }
            if (numero == 4) {
                for (Map.Entry<String, Integer> entry : conjuntMobils.entrySet()) {
                    Object key = entry.getKey();
                    int value = entry.getValue();
                    System.out.println(value + "-" + key);
                }
            }
            numero = sc.nextInt();
        }
    }
}
