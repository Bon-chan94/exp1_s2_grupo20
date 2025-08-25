public class DescuentoCategoria extends Decorator {
    private final String categoriaObjetivo; // p.ej. "chaqueta"
    private final double porcentaje;        // p.ej. 20

    public DescuentoCategoria(Main.Component componente, String categoriaObjetivo, double porcentaje) {
        super(componente);
        this.categoriaObjetivo = categoriaObjetivo.toLowerCase();
        this.porcentaje = porcentaje;
    }

    @Override
    public double precio() {
        double p = componente.precio();
        if (componente.tipo().toLowerCase().equals(categoriaObjetivo)) {
            return p * (100.0 - porcentaje) / 100.0;
        }
        return p;
    }

    @Override
    public String detalle() {
        return componente.detalle() + " + DescuentoCategoria(" + categoriaObjetivo + ", " + porcentaje+"%)";
}
    public interface Command {
        void Ejecutar();
    }


}
