package aricHotels;

public class Reserva {
    private String codigoReserva;
    private Habitacion habitacion;
    private EstadoReserva estadoReserva;
    private double depositoPagado;

    public Reserva(String codigoReserva, Habitacion habitacion, double depositoPagado) {
        this.codigoReserva = codigoReserva;
        this.habitacion = habitacion;
        this.estadoReserva = EstadoReserva.CONFIRMADA;
        this.depositoPagado = depositoPagado;
    }

    public double calcularPenalizacion(int horasAntelacion) {
        // RN02: Sin cargo >= 48h; si es < 48h se retiene el deposito pagado
        if (horasAntelacion >= 48) {
            return 0.0;
        }
        return this.depositoPagado;
    }

    public double[] cancelarReserva(int horasAntelacion) {
        double penalizacion = calcularPenalizacion(horasAntelacion);
        double reembolso = this.depositoPagado - penalizacion;
        this.estadoReserva = EstadoReserva.CANCELADA;
        this.habitacion.cambiarEstado(EstadoHabitacion.LIMPIA);
        return new double[]{penalizacion, reembolso};
    }

    public String getCodigoReserva() { return codigoReserva; }
    public Habitacion getHabitacion() { return habitacion; }
    public EstadoReserva getEstadoReserva() { return estadoReserva; }
    public double getDepositoPagado() { return depositoPagado; }
}