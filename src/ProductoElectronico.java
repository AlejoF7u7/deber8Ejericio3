public class ProductoElectronico extends Producto{
    private String marca;
    private double garantiaMeses;

    public ProductoElectronico(String codigo, String nombre, double precioBase, int stock, String marca, double garantiaMeses) {
        super(codigo, nombre, precioBase, stock);
        this.setMarca(marca);
        this.setGarantiaMeses(garantiaMeses);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("error: la marca no puede ser nula o vacía" );
        }
        this.marca = marca;
    }

    public double getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(double garantiaMeses) {
        if (garantiaMeses < 0) {
            throw new IllegalArgumentException("error: la garantía no puede ser negativa" );
        }
        this.garantiaMeses = garantiaMeses;
    }
    @Override
    public  double calcularPrecioFinal() {
        return getPrecioBase() * 1.12;
    }

    @Override
    public String toString() {
        return super.toString() + ", Marca: " + marca + ", Garantía (meses): " + garantiaMeses;
    }
    // Métodos extra
    public boolean aplicarGarantia() {
        return garantiaMeses == 12; // Retorna true si es exactamente un año
    }

    public double aplicarGarantia(int mesesExtras) {
        if (mesesExtras <= 0) return 0;
        return mesesExtras * 10.0; // Costo fijo por mes extra
    }
}
