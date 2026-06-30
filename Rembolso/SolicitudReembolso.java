public class SolicitudReembolso {
    private double monto;
    private String descripcion;

    public SolicitudReembolso(double monto, String descripcion) {
        this.monto = monto;
        this.descripcion = descripcion;
    }

    public double getMonto() { return monto; }
    public String getDescripcion() { return descripcion; }
}