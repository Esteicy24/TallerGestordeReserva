import java.util.Scanner;

public class Validador {
    public static int leerEntero(Scanner sc, String mensaje) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            if (sc.hasNextInt()) {
                numero = sc.nextInt();
                sc.nextLine(); // limpio el enter que queda
                valido = true;
            } else {
                System.out.println("Ingresa un numero entero.");
                sc.nextLine(); // descarto lo que no es número
            }
        }

        return numero;
    }

    public static String leerTexto(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    public static boolean horaValida(int hora) {
        if (hora >= 8 && hora <= 17) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean nombreValido(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean servicioValido(int servicio) {
        if (servicio == 1 || servicio == 2 || servicio == 3) {
            return true;
        } else {
            return false;
        }
    }

    // Revisa si la hora ya está ocupada entre las reservas guardadas
    public static boolean horaDisponible(int[] horas, int totalReservas, int hora) {
        for (int i = 0; i < totalReservas; i++) {
            if (horas[i] == hora) {
                return false; // ya hay cita a esa hora
            }
        }
        return true;
    }
}