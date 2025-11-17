import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class SorteoLiga {

    private static final Random AZAR = new Random();
    private static final Scanner ENTRADA = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("****** SORTEO DE EQUIPOS PARA UNA LIGA PROFESIONAL ******");

        String fase = seleccionarFase();
        int cantidadEquipos = obtenerCantidadPorFase(fase);

        List<String> equipos = ingresarEquipos(cantidadEquipos);

        System.out.println();
        System.out.println("*** RESULTADO DEL SORTEO: " + fase.toUpperCase() + " ***");

        realizarSorteo(equipos, 1);

        System.out.println("*** PROCESO FINALIZADO ***");
    }

    // Solicita al usuario la fase del torneo
    private static String seleccionarFase() {
        while (true) {
            System.out.print("Ingrese la fase (octavos, cuartos, semifinales, finales): ");
            String fase = ENTRADA.nextLine().trim().toLowerCase();

            if (fase.equals("octavos") || fase.equals("cuartos") ||
                fase.equals("semifinales") || fase.equals("finales")) {
                return fase;
            }

            System.out.println("Fase no válida. Inténtelo nuevamente.");
        }
    }

    // Define la cantidad de equipos según la fase del torneo
    private static int obtenerCantidadPorFase(String fase) {
        switch (fase) {
            case "octavos": return 16;
            case "cuartos": return 8;
            case "semifinales": return 4;
            case "finales": return 2;
            default: return 0;
        }
    }

    // Pide al usuario los nombres de los equipos participantes
    private static List<String> ingresarEquipos(int cantidad) {
        List<String> listaEquipos = new ArrayList<>();
        System.out.println("Debe registrar " + cantidad + " equipos.");
        System.out.println("***** Escriba 'demo' si desea generar Nombres Automáticos.******");

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Nombre del equipo " + (i + 1) + ": ");
            String nombre = ENTRADA.nextLine().trim();

            if (nombre.equalsIgnoreCase("demo")) {
                return crearEquiposDemo(cantidad);
            }
            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío. Intente otra vez.");
                i--;
                continue;
            }
            if (listaEquipos.contains(nombre)) {
                System.out.println("Este nombre ya fue ingresado. Elija uno diferente.");
                i--;
                continue;
            }
            listaEquipos.add(nombre);
        }
        return listaEquipos;
    }

    // Genera una lista de equipos de ejemplo
    private static List<String> crearEquiposDemo(int cantidad) {
        List<String> demo = new ArrayList<>();
        for (int i = 1; i <= cantidad; i++) {
            demo.add("Equipo_" + i);
        }
        System.out.println("Lista generada automáticamente: " + demo);
        return demo;
    }

    /**
     * Método recursivo que organiza los emparejamientos del sorteo.
     * Se asegura de:
     * - No repetir equipos.
     * - No emparejar un equipo consigo mismo.
     */
    private static void realizarSorteo(List<String> equiposRestantes, int nroPartido) {
        if (equiposRestantes.isEmpty()) {
            return;
        }

        int indice1 = AZAR.nextInt(equiposRestantes.size());
        String equipoA = equiposRestantes.remove(indice1);

        int indice2 = AZAR.nextInt(equiposRestantes.size());
        String equipoB = equiposRestantes.remove(indice2);

        System.out.printf("Partido %d: %s vs %s%n", nroPartido, equipoA, equipoB);

        realizarSorteo(equiposRestantes, nroPartido + 1);
    }
}
