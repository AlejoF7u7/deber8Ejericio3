public class Main {
    public static void main(String[] args) {
        System.out.println("Sistema de Gestión de Inventario");
        // probramos con precios negativos
        try {
            Producto teleMala = new ProductoElectronico("P001", "SMART TV", -50.0, 10, "Samsung", 24);
        } catch (PrecioInvalidoException e) {
            System.out.println("El precio es invalido" + e.getMessage());
        }

        //PROBRAMOS PRODUCTO CON CODIGO VACIO

        try {
            Producto ropaMala = new ProductoRopa("", "Camiseta", 20.0, 15, "M", "Algodón");
        } catch (IllegalArgumentException e) {
            System.out.println("El código es invalido: " + e.getMessage());
        }
        System.out.println("\n--- GESTIÓN TIENDA ---");
        Inventario tienda = new Inventario("Supermaxi");

        //agregamos 10 productos al inventario mixtos
        // --- Electrónicos ---
        String c1 = Inventario.generarCodigo("ELEC");
        tienda.agregarProducto(new ProductoElectronico(c1, "Smart TV LG 55'", 600, 10, "LG", 12));

        String c2 = Inventario.generarCodigo("ELEC");
        tienda.agregarProducto(new ProductoElectronico(c2, "Laptop HP Pavilion", 850, 5, "HP", 12));

        String c3 = Inventario.generarCodigo("ELEC");
        tienda.agregarProducto(new ProductoElectronico(c3, "Audífonos Sony", 45, 20, "Sony", 6));

        String c4 = Inventario.generarCodigo("ELEC");
        tienda.agregarProducto(new ProductoElectronico(c4, "Mouse Inalámbrico", 15, 50, "Genius", 3));

        // --- Alimentos ---
        String c5 = Inventario.generarCodigo("ALIM");
        tienda.agregarProducto(new ProductoAlimenticio(c5, "Leche Entera", 1.50, 50, "2025-12-01", true));

        String c6 = Inventario.generarCodigo("ALIM");
        tienda.agregarProducto(new ProductoAlimenticio(c6, "Arroz Flor 5kg", 6.50, 30, "2026-01-01", false));

        String c7 = Inventario.generarCodigo("ALIM");
        tienda.agregarProducto(new ProductoAlimenticio(c7, "Yogurt Griego", 2.00, 15, "2025-10-15", true));

        // --- Ropa ---
        String c8 = Inventario.generarCodigo("ROPA");
        tienda.agregarProducto(new ProductoRopa(c8, "Jeans Levi's", 60, 4, "32", "Denim")); // Stock bajo (4)

        String c9 = Inventario.generarCodigo("ROPA");
        tienda.agregarProducto(new ProductoRopa(c9, "Camiseta Polo", 25, 12, "M", "Algodón"));

        String c10 = Inventario.generarCodigo("ROPA");
        tienda.agregarProducto(new ProductoRopa(c10, "Chaqueta Impermeable", 45, 8, "L", "Sintético"));


    //realizamos una venta

        try {
        System.out.println("\nVendiendo 2 Smart TV");
        double totalPagar = tienda.venderProducto(c1, 2);
        System.out.println("Venta realizada. Total a cobrar: $" + totalPagar);
    } catch (Exception e) {
        System.out.println("Error en venta: " + e.getMessage());
    }

    // venta con stock insuficiente
        try {
        System.out.println("\nIntentando vender 100 fundas de arroz (Stock: 30)...");
        tienda.venderProducto(c6, 100);
    } catch (StockInsuficienteException e) {
        System.out.println("Excepción Stock: " + e.getMessage());
    }

    // buscar producto inexistente
        try {
        System.out.println("\nBuscando producto que no existe...");
        tienda.buscarPorCodigo("abc-4444");
    } catch (ProductoNoEncontradoException e) {
        System.out.println("Excepción Búsqueda: " + e.getMessage());
    }

    //Calcular valor total del inventario
        System.out.println("\nValor Total del Inventario: $" + tienda.calcularValorInventario());

        System.out.println("\nProductos con stock crítico (<5):");
        for (Producto p : tienda.listarProductosBajoStock(5)) {
        System.out.println("- " + p.getNombre() + " (Quedan: " + p.getStock() + ")");
    }

        System.out.println("\n--- Inventario Ordenado por Precio Final ---");
        tienda.ordenarPorPrecio();
        tienda.mostrarInventario();
}
}
