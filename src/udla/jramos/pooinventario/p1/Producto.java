package udla.jramos.pooinventario.p1;

public abstract class Producto {

    private int id;
    private String nombre;
    private double precioBase;
    private int cantidad;
    private static int contadorId = 1;

    public Producto(String nombre, double precioBase, int cantidad) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.cantidad = cantidad;
    }

    /** Método polimórfico */
    public abstract double calcularPrecioVenta();

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
    public int getCantidad() { return cantidad; }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void reducirStock(int unidades) {
        if (unidades <= cantidad) {
            cantidad -= unidades;
        } else {
            System.out.println("Error: Stock insuficiente.");
        }
    }

    public void mostrarInfo() {
        System.out.println("  Nombre: " + nombre);
        System.out.println("  Precio Base: $" + precioBase);
        System.out.println("  Cantidad en stock: " + cantidad);
    }
}

