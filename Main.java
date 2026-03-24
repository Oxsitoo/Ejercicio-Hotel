public class Main {
    public static void main(String[] args) {

        Habitacion habitacion1 = new Habitacion(101, "Doble", 150000, true);
        Huesped huesped1 = new Huesped("Yuri", 12345);

        Reserva reserva1 = Reserva.registrarReserva(huesped1, habitacion1, 3);

        if (reserva1 != null) {
            Pago pago1 = new Pago("Tarjeta", reserva1);

            reserva1.mostrarResumen();
            pago1.mostrarPago();
        }
    }
}