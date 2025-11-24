package udla.jramos.pooinventario.p1;

public class ProductoPerecedero extends Producto {

    private String fechaCaducidad;

    public ProductoPerecedero(String nombre, double precioBase, int cantidad, String fechaCaducidad) {
        super(nombre, precioBase, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public double calcularPrecioVenta() {
        return getPrecioBase() * 1.20;  // +20% utilidad normal
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\n--- PRODUCTO PERECEDERO (ID: " + getId() + ") ---");
        super.mostrarInfo();
        System.out.println("  Fecha de Caducidad: " + fechaCaducidad);
        System.out.println("  Precio de Venta: $" + calcularPrecioVenta());
    }
}
