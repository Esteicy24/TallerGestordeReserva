import java.util.Scanner;

public class Operaciones {

    
    public static final int MAX_RESERVAS = 10;

    
    private static String[] clientes = new String[MAX_RESERVAS];
    private static int[] horas = new int[MAX_RESERVAS];
    private static int[] servicios = new int[MAX_RESERVAS]; 
    private static int totalReservas = 0;

    
    public static void agendar(Scanner sc) {
        if (totalReservas >= MAX_RESERVAS) {
            System.out.println("La agenda ya esta llena.");
            return;
        }

        String nombre = Validador.leerTexto(sc, "Nombre del cliente: ");
        if (!Validador.nombreValido(nombre)) {
            System.out.println("El nombre no puede estar vacio.");
            return;
        }

        int hora = Validador.leerEntero(sc, "Hora (8 a 17, en punto): ");
        if (!Validador.horaValida(hora)) {
            System.out.println("Hora fuera del horario de atencion.");
            return;
        }

        if (!Validador.horaDisponible(horas, totalReservas, hora)) {
            System.out.println("Esa hora ya esta ocupada.");
            return;
        }

        System.out.println("Servicios: 1=Corte ($25.000), 2=Tinte ($60.000), 3=Manicure ($30.000)");
        int servicio = Validador.leerEntero(sc, "Elige el codigo del servicio: ");
        if (!Validador.servicioValido(servicio)) {
            System.out.println("Servicio no valido.");
            return;
        }

       
        clientes[totalReservas] = nombre.trim();
        horas[totalReservas] = hora;
        servicios[totalReservas] = servicio;
        totalReservas++;

        System.out.println("Reserva agendada.");
    }

    
    public static void listar() {
        if (totalReservas == 0) {
            System.out.println("Aun no hay reservas.");
            return;
        }

        System.out.println("\n--- Reservas del dia ---");
        for (int i = 0; i < totalReservas; i++) {
            System.out.println((i + 1) + ". " + clientes[i] + " - " + horas[i] + ":00 - " + obtenerNombreServicio(servicios[i]));
        }
    }

    
    public static void cancelar(Scanner sc) {
        if (totalReservas == 0) {
            System.out.println("No hay reservas para cancelar.");
            return;
        }

        listar();
        int numero = Validador.leerEntero(sc, "Numero de reserva a cancelar: ");
        if (numero < 1 || numero > totalReservas) {
            System.out.println("Ese numero de reserva no existe.");
            return;
        }

        int indice = numero - 1; 

        
        for (int i = indice; i < totalReservas - 1; i++) {
            clientes[i] = clientes[i + 1];
            horas[i] = horas[i + 1];
            servicios[i] = servicios[i + 1];
        }

       
        totalReservas--;
        clientes[totalReservas] = null;
        horas[totalReservas] = 0;
        servicios[totalReservas] = 0;

        System.out.println("Reserva cancelada.");
    }

    
    public static void reporte() {
        int totalFacturado = 0;

        for (int i = 0; i < totalReservas; i++) {
            totalFacturado += obtenerPrecioServicio(servicios[i]);
        }

        System.out.println("\n--- Reporte del dia ---");
        System.out.println("Total de citas: " + totalReservas);
        System.out.println("Dinero facturado: $" + totalFacturado);
    }

    
    private static String obtenerNombreServicio(int codigo) {
        if (codigo == 1) {
            return "Corte de cabello";
        } else if (codigo == 2) {
            return "Tinte";
        } else if (codigo == 3) {
            return "Manicure";
        } else {
            return "Desconocido";
        }
    }

    
    private static int obtenerPrecioServicio(int codigo) {
        if (codigo == 1) {
            return 25000;
        } else if (codigo == 2) {
            return 60000;
        } else if (codigo == 3) {
            return 30000;
        } else {
            return 0;
        }
    }
}