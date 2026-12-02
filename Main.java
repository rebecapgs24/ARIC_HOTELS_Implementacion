package aricHotels;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creamos dos habitaciones ocupadas y sus reservas confirmadas de prueba
        Habitacion hab101 = new Habitacion("101", "Suite Deluxe", EstadoHabitacion.OCUPADA);
        Habitacion hab102 = new Habitacion("102", "Doble Superior", EstadoHabitacion.OCUPADA);

        Reserva[] reservas = new Reserva[2];
        reservas[0] = new Reserva("RES12345", hab101, 150.0);
        reservas[1] = new Reserva("RES67890", hab102, 108.0);

        System.out.println("ARIC HOTELS - MODULO DE CANCELACION (CU06)");
        System.out.println("Reservas activas de prueba: RES12345 (Hab. 101) y RES67890 (Hab. 102)");

        Reserva reservaEncontrada = null;

        while (reservaEncontrada == null) {
            System.out.print("\nIntroduzca el codigo de reserva a cancelar: ");
            String codigo = sc.nextLine();

            for (int i = 0; i < reservas.length; i++) {
                if (reservas[i].getCodigoReserva().equals(codigo)) {
                    reservaEncontrada = reservas[i];
                }
            }

            if (reservaEncontrada == null) {
                System.out.println("[ERROR] Codigo de reserva no encontrado. Intentelo de nuevo.");
            }
        }

        System.out.print("Cuantas horas faltan para el check-in? ");
        int horas = Integer.parseInt(sc.nextLine());

        double[] resultado = reservaEncontrada.cancelarReserva(horas);

        System.out.println("\nRESULTADO DE LA CANCELACION (RN02)");
        System.out.println("Codigo Reserva:     " + reservaEncontrada.getCodigoReserva());
        System.out.println("Nuevo Estado:       " + reservaEncontrada.getEstadoReserva());
        System.out.println("Deposito inicial:   " + reservaEncontrada.getDepositoPagado() + " EUR");
        System.out.println("Penalizacion:       " + resultado[0] + " EUR");
        System.out.println("Importe a devolver: " + resultado[1] + " EUR");
        System.out.println("Estado Hab. " + reservaEncontrada.getHabitacion().getNumero() + ":    " + reservaEncontrada.getHabitacion().getEstado());

        sc.close();
    }
}