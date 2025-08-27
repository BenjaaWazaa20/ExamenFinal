package mx.edu.itses.poo.ibmy.reservahotel;
import java.time.LocalDate;
public class Reserva {
    private String nombreHuesped;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int numeroHabitacion;

    public Reserva(String nombreHuesped, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroHabitacion) {
        this.nombreHuesped = nombreHuesped;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroHabitacion = numeroHabitacion;
    }

    public String getNombreHuesped() {
        return nombreHuesped;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "nombreHuesped='" + nombreHuesped + '\'' +
                ", fechaEntrada=" + fechaEntrada +
                ", fechaSalida=" + fechaSalida +
                ", numeroHabitacion=" + numeroHabitacion +
                '}';
    }
}    
    
