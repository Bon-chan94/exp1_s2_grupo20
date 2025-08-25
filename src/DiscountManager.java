public class DiscountManager {

    private static DiscountManager instance;

    private DiscountManager() {
    }

    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    public double applyDiscount(String clothingType, double price) {
        double finalPrice = price;

        switch (clothingType.toLowerCase()) {
            case "camisa":
                finalPrice = price * 0.90; // 10% de descuento
                break;
            case "pantalon":
                finalPrice = price * 0.85; // 15% de descuento
                break;
            case "chaqueta":
                finalPrice = price * 0.80; // 20% de descuento
                break;
            default:
                finalPrice = price; // sin descuento
                break;
        }

        return finalPrice;
    }
    public static class DescuentoPorcentaje extends Decorator {
        private final double porcentaje; // 0..100

        public DescuentoPorcentaje(Main.Component componente, double porcentaje) {
            super(componente);
            this.porcentaje = porcentaje;
        }

        @Override
        public double precio() {
            double p = componente.precio();
            return p * (100.0 - porcentaje) / 100.0;
        }

        @Override
        public String detalle() {
            return componente.detalle() + " + DescuentoPorcentaje(" + porcentaje + "%)";
        }
    }
}