public abstract class Decorator implements Main.Component {
    protected final Main.Component componente;

    protected Decorator(Main.Component componente) {
        this.componente = componente;
    }

    @Override
    public String tipo() { return componente.tipo(); }

    @Override
    public String detalle() { return componente.detalle();}
}