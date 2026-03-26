public class Reserva {
    private int cantidadNoches;
    private Habitacion habitacion;
    private Huesped huesped;

    public Reserva(int cantidadNoches, Habitacion habitacion, Huesped huesped) {
        this.cantidadNoches = cantidadNoches;
        this.habitacion = habitacion;
        this.huesped = huesped;
    }

    public static Reserva registrarReserva(Huesped huesped, Habitacion habitacion, int noches) {

        if (!habitacion.isDisponible()) {
            System.out.println("Habitación no disponible");
            return null;
        }

        if (noches <= 0) {
            System.out.println("Número de noches inválido");
            return null;
        }

        habitacion.asignarHuesped(huesped);

        return new Reserva(noches, habitacion, huesped);
    }

    public float costoTotalReserva() {
        return cantidadNoches * habitacion.getPrecioNoche();
    }

    public void mostrarResumen() {
        System.out.println("El huésped " + huesped.getNombre() +
                " reservó la habitación " + habitacion +
                " por " + cantidadNoches +
                " noches. Total: $" + costoTotalReserva());
    }
}