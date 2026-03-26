public class Habitacion {
    private int numero;
    private String tipo;
    private float precioNoche;
    private boolean disponible;
    private Huesped huesped;

    public Habitacion(int numero, String tipo, float precioNoche, boolean disponible) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioNoche = precioNoche;
        this.disponible = disponible;
    }

    public float getPrecioNoche() {
        return precioNoche;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void asignarHuesped(Huesped huesped) {
        this.huesped = huesped;
        this.disponible = false;
    }

    @Override
    public String toString() {
        return "N° " + numero + " (" + tipo + ")";
    }
}