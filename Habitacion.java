package aricHotels;

public class Habitacion {
    private String numero;
    private String tipo;
    private EstadoHabitacion estado;

    public Habitacion(String numero, String tipo, EstadoHabitacion estado) {
        this.numero = numero;
        this.tipo = tipo;
        this.estado = estado;
    }

    public void cambiarEstado(EstadoHabitacion nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public String getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public EstadoHabitacion getEstado() { return estado; }
}