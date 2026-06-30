
public class Cajero extends Empleado {
    @Override
    public void procesarSolicitud(SolicitudReembolso solicitud) {
        if (solicitud.getMonto() <= 20) {
            System.out.println("Cajero: Aprobé el reembolso de $" + solicitud.getMonto() + " por '" + solicitud.getDescripcion() + "'.");
        } else if (siguienteManejador != null) {
            System.out.println("Cajero: Supera mi límite. Pasando al Supervisor...");
            siguienteManejador.procesarSolicitud(solicitud);
        }
    }
}

