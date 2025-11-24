package udla.jramos.pooinventario.p1;

public class ProductoNoPerecedero extends Producto {

    private String categoria;

    public ProductoNoPerecedero(String nombre, double precioBase, int cantidad, String categoria) {
        super(nombre, precioBase, cantidad);
        this.categoria = categoria;
    }

    @Override
    public double calcularPrecioVenta() {
        return getPrecioBase() * 1.35;  // +35% utilidad
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\n--- PRODUCTO NO PERECEDERO (ID: " + getId() + ") ---");
        super.mostrarInfo();
        System.out.println("  Categoría: " + categoria);
        System.out.println("  Precio de Venta: $" + calcularPrecioVenta());
    }
}
