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
            // Un menu grafico para el usuario
            System.out.println("----------------------------------");
            System.out.println("- Inicio");
            System.out.println("- Contacto");
            System.out.println("- Productos");
            System.out.println(" ");
            System.out.println("Para salir de programa, escribe 'Fin'. ");
            System.out.println("---- Escribe una pagina que quieres visitar -------------");

            String paginaEntrante = sc.nextLine();
            // Pasamos la pagina a minusculas, para que el usuario podria poner como quiera la pagina.
            String pagina = paginaEntrante.toLowerCase();

            // Si la opcion es inicio o contacto o productos, lo contamos como ha visitado la pagina.
            if (pagina.equals("inicio") || pagina.equals("contacto") || pagina.equals("productos")) {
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
            } else if (pagina.equals("fin")){
                System.out.println("Paginas visitadas: ");

                for (Map.Entry<String, Integer> p : paginas.entrySet()) {
                    System.out.println("Página: " + p.getKey() + " - Visitas: " + p.getValue());
                }

                programa = false;
            // Lo manejamos para las paginas que no existen.
            } else {
                System.out.println("La pagina no existe!");
            }
        }

        sc.close();
    }
}