package udla.jramos.pooinventario.p1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static List<Producto> inventario = new ArrayList<>();
    private static double gananciasTotales = 0;

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero();

            switch (opcion) {
                case 1 -> ingresarPerecedero();
                case 2 -> ingresarNoPerecedero();
                case 3 -> eliminarProducto();
                case 4 -> mostrarInventario();
                case 5 -> reabastecerStock();
                case 6 -> venderProducto();
                case 7 -> mostrarGanancias();
                case 8 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 8);
    }

    private static void mostrarMenu() {
        System.out.println("""
                
                ========= MINI SUPERMERCADO =========
                1. Ingresar Producto Perecedero
                2. Ingresar Producto No Perecedero
                3. Eliminar Producto por ID
                4. Mostrar Inventario
                5. Reabastecer Stock
                6. Vender Producto
                7. Mostrar Ganancias Totales
                8. Salir
                ======================================
                Opción: """);
    }

    private static int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.print("Debe ingresar un número: ");
            scanner.nextLine();
        }
        int numero = scanner.nextInt();
        scanner.nextLine();
        return numero;
    }

    private static void ingresarPerecedero() {
        System.out.println("\n--- Nuevo Producto Perecedero ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio base: ");
        double precio = Double.parseDouble(scanner.nextLine());

        System.out.print("Cantidad: ");
        int cant = leerEntero();

        System.out.print("Fecha de caducidad: ");
        String fecha = scanner.nextLine();

        Producto p = new ProductoPerecedero(nombre, precio, cant, fecha);
        inventario.add(p);

        System.out.println("Producto agregado con ID: " + p.getId());
    }

    private static void ingresarNoPerecedero() {
        System.out.println("\n--- Nuevo Producto No Perecedero ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio base: ");
        double precio = Double.parseDouble(scanner.nextLine());

        System.out.print("Cantidad: ");
        int cant = leerEntero();

        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();

        Producto p = new ProductoNoPerecedero(nombre, precio, cant, categoria);
        inventario.add(p);

        System.out.println("Producto agregado con ID: " + p.getId());
    }

    private static void eliminarProducto() {
        System.out.print("ID del producto a eliminar: ");
        int id = leerEntero();

        if (inventario.removeIf(p -> p.getId() == id)) {
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("No existe ese ID.");
        }
    }

    private static void mostrarInventario() {
        if (inventario.isEmpty()) {
            System.out.println("Inventario vacío.");
            return;
        }
        for (Producto p : inventario) p.mostrarInfo();
    }

    private static void reabastecerStock() {
        System.out.print("ID del producto a reabastecer: ");
        int id = leerEntero();

        for (Producto p : inventario) {
            if (p.getId() == id) {
                System.out.print("Cantidad a agregar: ");
                int extra = leerEntero();
                p.setCantidad(p.getCantidad() + extra);
                System.out.println("Stock actualizado.");
                return;
            }
        }
        System.out.println("ID no encontrado.");
    }

    private static void venderProducto() {
        System.out.print("ID del producto a vender: ");
        int id = leerEntero();

        for (Producto p : inventario) {
            if (p.getId() == id) {

                System.out.println("Stock disponible: " + p.getCantidad());
                System.out.print("Cantidad a vender: ");
                int cant = leerEntero();

                if (cant > p.getCantidad()) {
                    System.out.println("Stock insuficiente.");
                    return;
                }

                p.reducirStock(cant);
                double ganancia = cant * p.calcularPrecioVenta();
                gananciasTotales += ganancia;

                System.out.println("Venta realizada. Ganancia: $" + ganancia);
                return;
            }
        }
        System.out.println("ID no encontrado.");
    }

    private static void mostrarGanancias() {
        System.out.printf("Ganancias Totales: $%.2f\n", gananciasTotales);
    }
}

