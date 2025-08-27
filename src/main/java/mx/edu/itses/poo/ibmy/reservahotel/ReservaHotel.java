package mx.edu.itses.poo.ibmy.reservahotel;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.time.temporal.ChronoUnit;

public class ReservaHotel {
    private static ArrayList<Habitacion> habitaciones = new ArrayList<>();
    private static ArrayList<Reserva> reservas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        do {
            try {
                mostrarMenu();
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                switch (opcion) {
                    case 1:
                        agregarHabitacion();
                        break;
                    case 2:
                        registrarReserva();
                        break;
                    case 3:
                        cancelarReserva();
                        break;
                    case 4:
                        listarHabitacionesDisponibles();
                        break;
                    case 5:
                        buscarReserva();
                        break;
                    case 6:
                        calcularTotalReserva();
                        break;
                    case 7:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida. Inténtelo de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine(); // Limpiar el buffer
                opcion = 0; // Para que el bucle continúe
            }
        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Sistema de Reservas de Hotel ---");
        System.out.println("1. Agregar habitación");
        System.out.println("2. Registrar reserva");
        System.out.println("3. Cancelar reserva");
        System.out.println("4. Listar habitaciones disponibles");
        System.out.println("5. Buscar reserva");
        System.out.println("6. Calcular total de reserva");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void agregarHabitacion() {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Número de habitación: ");
            int numero = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Tipo (individual, doble, suite): ");
            String tipo = scanner.nextLine();

            System.out.print("Precio por noche: ");
            double precio = scanner.nextDouble();
            scanner.nextLine();

            if (precio <= 0) {
                System.out.println("El precio debe ser un valor positivo.");
                return;
            }

            habitaciones.add(new Habitacion(numero, tipo, precio));
            System.out.println("Habitación agregada exitosamente.");
        } catch (InputMismatchException e) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Entrada inválida. Asegúrese de ingresar los tipos de datos correctos.");
            scanner.nextLine();
        }
    }

    private static void registrarReserva() {
        try {
            System.out.print("Nombre del huésped: ");
            String nombre = scanner.nextLine();

            System.out.print("Número de habitación a reservar: ");
            int numeroHabitacion = scanner.nextInt();
            scanner.nextLine();

            Habitacion habitacion = buscarHabitacionPorNumero(numeroHabitacion);
            if (habitacion == null) {
                System.out.println("Habitación no encontrada.");
                return;
            }

            if (!habitacion.isDisponible()) {
                System.out.println("La habitación no está disponible.");
                return;
            }
            Scanner scanner = new Scanner(System.in);
            System.out.print("Fecha de entrada (YYYY-MM-DD): ");
            String fechaEntradaStr = scanner.nextLine();

            System.out.print("Fecha de salida (YYYY-MM-DD): ");
            String fechaSalidaStr = scanner.nextLine();

            LocalDate fechaEntrada = LocalDate.parse(fechaEntradaStr);
            LocalDate fechaSalida = LocalDate.parse(fechaSalidaStr);

            if (fechaSalida.isBefore(fechaEntrada) || fechaSalida.isEqual(fechaEntrada)) {
                System.out.println("Las fechas son incoherentes. La fecha de salida debe ser posterior a la de entrada.");
                return;
            }

            reservas.add(new Reserva(nombre, fechaEntrada, fechaSalida, numeroHabitacion));
            habitacion.setEstado("ocupada");
            System.out.println("Reserva registrada exitosamente.");
        } catch (Exception e) {
            System.out.println("Error al registrar la reserva. Verifique el formato de las fechas y los datos.");
        }
    }

    private static void cancelarReserva() {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Ingrese el nombre del huésped o el número de habitación para cancelar la reserva: ");
            String input = scanner.nextLine();

            Reserva reservaEncontrada = null;
            for (Reserva r : reservas) {
                if (r.getNombreHuesped().equalsIgnoreCase(input) || String.valueOf(r.getNumeroHabitacion()).equals(input)) {
                    reservaEncontrada = r;
                    break;
                }
            }

            if (reservaEncontrada != null) {
                Habitacion habitacion = buscarHabitacionPorNumero(reservaEncontrada.getNumeroHabitacion());
                if (habitacion != null) {
                    habitacion.setEstado("disponible");
                }
                reservas.remove(reservaEncontrada);
                System.out.println("Reserva cancelada exitosamente.");
            } else {
                System.out.println("Reserva no encontrada.");
            }
        } catch (Exception e) {
            System.out.println("Error al cancelar la reserva. Inténtelo de nuevo.");
        }
    }

    private static void listarHabitacionesDisponibles() {
        System.out.println("\n--- Habitaciones Disponibles ---");
        boolean hayDisponibles = false;
        for (Habitacion h : habitaciones) {
            if (h.isDisponible()) {
                System.out.println(h);
                hayDisponibles = true;
            }
        }
        if (!hayDisponibles) {
            System.out.println("No hay habitaciones disponibles en este momento.");
        }
    }

    private static void buscarReserva() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el nombre del huésped para buscar la reserva: ");
        String nombre = scanner.nextLine();

        boolean encontrada = false;
        for (Reserva r : reservas) {
            if (r.getNombreHuesped().equalsIgnoreCase(nombre)) {
                System.out.println("Reserva encontrada: " + r);
                encontrada = true;
            }
        }

        if (!encontrada) {
            System.out.println("No se encontró ninguna reserva para ese huésped.");
        }
    }

    private static void calcularTotalReserva() {
        try {
            System.out.print("Ingrese el número de la habitación de la reserva: ");
            int numeroHabitacion = scanner.nextInt();
            scanner.nextLine();

            Reserva reservaEncontrada = null;
            for (Reserva r : reservas) {
                if (r.getNumeroHabitacion() == numeroHabitacion) {
                    reservaEncontrada = r;
                    break;
                }
            }

            if (reservaEncontrada != null) {
                Habitacion habitacion = buscarHabitacionPorNumero(numeroHabitacion);
                if (habitacion != null) {
                    long noches = ChronoUnit.DAYS.between(reservaEncontrada.getFechaEntrada(), reservaEncontrada.getFechaSalida());
                    double total = noches * habitacion.getPrecioPorNoche();
                    System.out.printf("El costo total de la reserva es: $%.2f%n", total);
                }
            } else {
                System.out.println("No se encontró una reserva para esa habitación.");
            }
        } catch (InputMismatchException e) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Entrada inválida. Por favor, ingrese un número.");
            scanner.nextLine();
        }
    }

    private static Habitacion buscarHabitacionPorNumero(int numero) {
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero) {
                return h;
            }
        }
        return null;
    }
}
