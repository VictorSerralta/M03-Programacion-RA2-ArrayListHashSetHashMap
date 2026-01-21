import java.util.*;

public class MatriculaAUnCicle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String,String> alumne = new HashMap<>();
        ArrayList<String> DAM = new ArrayList<>();
        ArrayList<String> ASIX = new ArrayList<>();
        ArrayList<String> SMIX = new ArrayList<>();
        int num = sc.nextInt();
        while (num != 8) {
            if (num == 1) {
                String dni = sc.next();
                if (alumne.containsKey(dni)) {
                    System.out.println("Ja existeix un alumne amb aquest DNI");
                } else {
                    String nom = sc.next();
                    String cognom = sc.next();
                    alumne.put(dni, nom + " " + cognom);
                    String cicle = sc.next();
                    if (cicle.equals("DAM")) {
                        DAM.add(dni);
                    } else if (cicle.equals("ASIX")) {
                        ASIX.add(dni);
                    } else {
                        SMIX.add(dni);
                    }
                }
            }
            if (num == 2) {
                String dni = sc.next();
                if (alumne.containsKey(dni)){
                    System.out.println(alumne.get(dni));
                } else {
                    System.out.println("Alumne no trobat.");
                }
            }
            if (num == 3) {
                String nom = sc.next();
                String cognom = sc.next();
                String buscado = nom + " " + cognom;
                boolean trobat = false;
                for (String dni : alumne.keySet()) {
                    if (alumne.get(dni).equals(buscado)) {
                        System.out.println(dni);
                        trobat = true;
                    }
                }
                if (!trobat) {
                    System.out.println("Cap alumne coincideix amb aquesta cerca.");
                }
            }
            if (num == 4) {
                String dni = sc.next();
                if (alumne.containsKey(dni)) {
                    alumne.remove(dni);
                    DAM.remove(dni);
                    ASIX.remove(dni);
                    SMIX.remove(dni);
                } else {
                    System.out.println("No existeix aquest dni");
                }
            }
            if (num == 5) {
                String dni = sc.next();
                if (alumne.containsKey(dni)) {
                    String nouCicle = sc.next();
                    DAM.remove(dni);
                    ASIX.remove(dni);
                    SMIX.remove(dni);
                    if (nouCicle.equals("DAM")) {
                        DAM.add(dni);
                    } else if (nouCicle.equals("ASIX")) {
                        ASIX.add(dni);
                    } else if (nouCicle.equals("SMIX")) {
                        SMIX.add(dni);
                    }
                }
            }
            if (num == 6) {
                String cicle = sc.next();
                if (cicle.equals("DAM")) {
                    System.out.println("Alumnes de DAM:");
                    for (String dni : DAM) {
                        System.out.println(dni + "-" + alumne.get(dni));
                    }
                }
                if (cicle.equals("ASIX")) {
                    System.out.println("Alumnes de ASIX:");
                    for (String dni : ASIX) {
                        System.out.println(dni + "-" + alumne.get(dni));
                    }
                }
                if (cicle.equals("SMIX")) {
                    System.out.println("Alumnes de SMIX:");
                    for (String dni : SMIX) {
                        System.out.println(dni + "-" + alumne.get(dni));
                    }
                }
            }
            if (num == 7) {
                System.out.println("--- Llistat complet d'alumnes ---");
                for (Map.Entry<String, String> entry : alumne.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    System.out.println(key + "-" + value);
                }
            }
            num = sc.nextInt();
        }
    }
}

