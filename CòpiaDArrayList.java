import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class CòpiaDArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numeros = new ArrayList<>();
        int numero = 0;
        while (numeros.size() < 10) {
            numero = sc.nextInt();
            numeros.add(numero);
        }
        ArrayList<Integer> copia = new ArrayList<>();
        copia.addAll(numeros);
        Collections.sort(copia);
        numeros.forEach(n -> System.out.print(n + " "));
        System.out.println();

        copia.forEach(n -> System.out.print(n + " "));
        System.out.println();
        boolean iguals = false;

        ArrayList<Integer> posicion = new ArrayList<>();
        for (int i = 0; i < numeros.size(); i++) {
            if (numeros.get(i).equals(copia.get(i))) {
                posicion.add(i + 1);
                iguals = true;
            }
        }
        if (iguals) System.out.println("Existeix valors iguals a les posicions:" + posicion);
        else System.out.println("No hi ha elements iguals");
    }
}
