public class Pago {
    private float totalPago;
    private String metodoPago;
    private Reserva reserva;

    public Pago(String metodoPago, Reserva reserva) {
        this.metodoPago = metodoPago;
        this.reserva = reserva;
        this.totalPago = calcularTotalPago();
    }

    public float calcularTotalPago() {
        return reserva.costoTotalReserva();
    }

    public void mostrarPago() {
        System.out.println("Metodo de pago: " + metodoPago);
        System.out.println("Total a pagar: $" + totalPago);
    }
}