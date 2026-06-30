public class Supervisor extends Empleado {
    @Override
    public void procesarSolicitud(SolicitudReembolso solicitud) {
        if (solicitud.getMonto() <= 100) {
            System.out.println("Supervisor: Aprobé el reembolso de $" + solicitud.getMonto() + " por '" + solicitud.getDescripcion() + "'.");
        } else if (siguienteManejador != null) {
            System.out.println("Supervisor: Supera mi límite. Pasando al Gerente...");
            siguienteManejador.procesarSolicitud(solicitud);
        }
    }
}

