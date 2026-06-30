public class Gerente extends Empleado {
    @Override
    public void procesarSolicitud(SolicitudReembolso solicitud) {
        
        System.out.println("Gerente: Yo me encargo. Aprobé el reembolso de $" + solicitud.getMonto() + " por '" + solicitud.getDescripcion() + "'.");
    }
}
