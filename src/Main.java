import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        DiscountManager discountManager = DiscountManager.getInstance();

        double precioCamisa = 20000;
        double precioConDescuento = discountManager.applyDiscount("camisa", precioCamisa);

        double precioPantalon = 30000;
        double precioPantalonConDescuento = discountManager.applyDiscount("pantalon", precioPantalon);

        double precioChaqueta = 150000;
        double precioChaquetaConDescuento = discountManager.applyDiscount("chaqueta", precioChaqueta);


        System.out.println("Precio original de la camisa: $" + precioCamisa);
        System.out.println("Precio con descuento aplicado: $" + precioConDescuento);

        System.out.println("Precio original del pantalón: $ " + precioPantalon);
        System.out.println("Precio con descuento aplicado $" + precioPantalonConDescuento);

        System.out.println("Precio original de la chaqueta $ " + precioChaqueta);
        System.out.println("precio con descuento aplicado $ " + precioChaquetaConDescuento);

    }

    public interface Component {
        double precio();   // precio final al consultarlo
        String tipo();     // "camisa", "pantalon", "chaqueta", etc.
        String detalle();  // para imprimir/debug
    }



    public class Carrito {
        private final List<Component> items = new ArrayList<>();

        public void agregar(Component c) { items.add(c); }
        public void eliminar(int index) {
            if (index >= 0 && index < items.size()) {
                items.remove(index);
            }
        }
        public Component get(int index) { return items.get(index); }
        public void set(int index, Component c) { items.set(index, c); }
        public int size() { return items.size(); }
        public List<Component> verItems() { return new ArrayList<>(items); }

        public double total() {
            double t = 0;
            for (Component c : items) {
                t += c.precio();
            }
            return t;
}
    }
    public class AgregarProductoCommand implements DescuentoCategoria.Command {
        private final Carrito carrito;
        private final Component producto;

        public AgregarProductoCommand(Carrito carrito, Component producto) {
            this.carrito = carrito;
            this.producto = producto;
        }

        @Override
        public void Ejecutar() { carrito.agregar(producto);}
    }

    public class EliminarProductoCommand implements DescuentoCategoria.Command {
        private final Carrito carrito;
        private final int index;

        public EliminarProductoCommand(Carrito carrito, int index) {
            this.carrito = carrito;
            this.index = index;
        }

        @Override
        public void Ejecutar() { carrito.eliminar(index);}
    }

    public class AplicarDescuentoCommand implements DescuentoCategoria.Command {
        private final Carrito carrito;
        private final int index;
        private final double porcentaje;

        public AplicarDescuentoCommand(Carrito carrito, int index, double porcentaje) {
            this.carrito = carrito;
            this.index = index;
            this.porcentaje = porcentaje;
        }

        @Override
        public void Ejecutar() {
            Component original = carrito.get(index);
            Component decorado = new DiscountManager.DescuentoPorcentaje(original, porcentaje);
            carrito.set(index, decorado);}
    }

    public class AplicarDescuentoCategoriaCommand implements DescuentoCategoria.Command {
        private final Carrito carrito;
        private final int index;
        private final String categoria;
        private final double porcentaje;

        public AplicarDescuentoCategoriaCommand(Carrito carrito, int index, String categoria, double porcentaje) {
            this.carrito = carrito;
            this.index = index;
            this.categoria = categoria;
            this.porcentaje = porcentaje;
        }

        @Override
        public void Ejecutar() {
            Component original = carrito.get(index);
            Component decorado = new DescuentoCategoria(original, categoria, porcentaje);
            carrito.set(index, decorado);}
    }
}