public class Producto implements Main.Component {
    private final String tipo;
    private final double precioBase;

    public Producto(String tipo, double precioBase) {
        this.tipo = tipo;
        this.precioBase = precioBase;
    }

    @Override
    public double precio() {
        // Aplica el descuento base del sistema (tu Singleton)
        return DiscountManager.getInstance().applyDiscount(tipo, precioBase);
    }

    @Override
    public String tipo() { return tipo; }

    @Override
    public String detalle() {
        return "Producto(" + tipo + ", base=" + precioBase+")";

    }
}