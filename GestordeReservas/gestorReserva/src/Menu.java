import java.util.Scanner;

public class Menu {
    public static void mostrarMenu() {
        
        System.out.println();
        System.out.println("=== MARTA PELUQUERIA ===");
        System.out.println("1. Agendar reserva");
        System.out.println("2. Listar reservas");
        System.out.println("3. Cancelar reserva");
        System.out.println("4. Reporte del dia");
        System.out.println("5. Salir");
    }

    public static int leerOpcion(Scanner sc) {
        return Validador.leerEntero(sc, "Elige una opcion: ");
    }
}