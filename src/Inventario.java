import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Inventario {
    private ArrayList<Producto> productos = new ArrayList<>();
    private String nombreTienda;

    public Inventario(String nombreTienda) {
        setNombreTienda(nombreTienda);
    }
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }
    public String getNombreTienda() {
        return nombreTienda;
    }
    public void setNombreTienda(String nombreTienda) {
        if (nombreTienda == null || nombreTienda.trim().isEmpty()) {
            throw new IllegalArgumentException("error: el nombre de la tienda no puede ser nulo o vacío" );
        }
        this.nombreTienda = nombreTienda;
    }
    public static String generarCodigo(String categoria) {
        int numero = (int) (Math.random() * 9000) + 1000;
        return categoria.substring(0, 3).toUpperCase() + "-" + numero;
    }
    public void agregarProducto(Producto p) {
        if (p == null) {
            throw new NullPointerException("El producto no puede ser nulo.");
        }
        this.productos.add(p);
    }
    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                return p; // Lo encontró
            }
        }
        throw new ProductoNoEncontradoException("Producto con código " + codigo + " no existe.");
    }

    public double venderProducto(String codigo, int cantidad) throws StockInsuficienteException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a vender debe ser positiva.");
        }
        Producto p = buscarPorCodigo(codigo);


        if (p.getStock() < cantidad) {
            throw new StockInsuficienteException("No hay suficiente stock. Disponible: " + p.getStock());
        }

        p.setStock(p.getStock() - cantidad);

        return p.calcularPrecioFinal() * cantidad;
    }

    public double calcularValorInventario() {
        if (productos.isEmpty()) {
            throw new IllegalStateException("Inventario vacío.");
        }
        double total = 0;
        for (Producto p : productos) {
            total += (p.calcularPrecioFinal() * p.getStock());
        }
        return total;
    }

    public ArrayList<Producto> listarProductosBajoStock(int minimo) {
        ArrayList<Producto> listaBaja = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getStock() < minimo) {
                listaBaja.add(p);
            }
        }
        return listaBaja;
    }

    public void ordenarPorPrecio() {
        Collections.sort(productos, new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return Double.compare(p1.calcularPrecioFinal(), p2.calcularPrecioFinal());
            }
        });
    }

    public void mostrarInventario() {
        for (Producto p : productos) {
            System.out.println( p.toString()+ "  \n"+ p.calcularPrecioFinal());
        }
    }

    }





