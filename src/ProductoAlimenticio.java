public class ProductoAlimenticio extends Producto{
    private String fechaVencimiento;
    private boolean requiereRefrigeracion;

    public ProductoAlimenticio(String codigo, String nombre, double precioBase, int stock, String fechaVencimiento, boolean requiereRefrigeracion) {
        super(codigo, nombre, precioBase, stock);
        this.setFechaVencimiento(fechaVencimiento);
        this.setRequiereRefrigeracion(requiereRefrigeracion);
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        if (fechaVencimiento == null || fechaVencimiento.trim().isEmpty()) {
            throw new IllegalArgumentException("error: la fecha de vencimiento no puede ser nula o vacía" );
        }
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean isRequiereRefrigeracion() {
        return requiereRefrigeracion;
    }

    public void setRequiereRefrigeracion(boolean requiereRefrigeracion) {

        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    @Override
    public String toString() {
        return super.toString() + ", Fecha de Caducidad: " + fechaVencimiento + ", Requiere Refrigeración: " + requiereRefrigeracion;
    }
    public double calcularPrecioFinal() {
        return getPrecioBase() ;
    }
}
