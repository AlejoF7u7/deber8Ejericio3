// Archivo: ProductoRopa.java
public class ProductoRopa extends Producto {
    private String talla;
    private String material;

    public ProductoRopa(String codigo, String nombre, double precioBase, int stock, String talla, String material) {
        super(codigo, nombre, precioBase, stock);
        setTalla(talla);
        setMaterial(material);
    }

    public void setTalla(String talla) {
        if (talla == null || talla.trim().isEmpty()) {
            throw new IllegalArgumentException("La talla es obligatoria.");
        }
        this.talla = talla;
    }

    public void setMaterial(String material) {
        if (material == null || material.trim().isEmpty()) {
            throw new IllegalArgumentException("El material es obligatorio.");
        }
        this.material = material;
    }

    // Sobrescritura: Cobra IVA del 12%
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.12;
    }
}