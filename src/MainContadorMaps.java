import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainContadorMaps {
    public static void main(String[] args) {
        // Declarando variable HashMap, Scanner y boolean para bucle.
        Map<String, Integer> paginas = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        boolean programa = true;

        while (programa) {
            System.out.println("Escribe un nombre de pagina que quieres visitar");
            System.out.println("Para salir de programa, escribe 'Fin'. ");

            String paginaEntrante = sc.nextLine();
            // Pasamos la pagina a minusculas, para que el usuario podria poner como quiera la pagina.
            String pagina = paginaEntrante.toLowerCase();

            if (!pagina.equals("fin")) {
                System.out.println("Has visitado la pagina " + pagina);

                // Si es la primer vez que el usuario visita la pagina, lo ponemos con el valor 1
                // sino, obtenemos las visitas de pagina y sumamos a ello +1.
                if (!paginas.containsKey(pagina)) {
                    paginas.put(pagina, 1);
                } else {
                    int visitas = paginas.get(pagina);
                    paginas.put(pagina, visitas + 1);
                }
                // Si la pagina o opcion es fin, mostramos todas las paginas visitadas y paramos la programa
            } else {
                System.out.println("Paginas visitadas: ");

                for (Map.Entry<String, Integer> p : paginas.entrySet()) {
                    System.out.println("Página: " + p.getKey() + " - Visitas: " + p.getValue());
                }

                programa = false;
            }
        }
        sc.close();
    }
}
