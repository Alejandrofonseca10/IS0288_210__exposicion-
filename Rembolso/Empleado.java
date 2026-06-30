public abstract class Empleado {
    protected Empleado siguienteManejador;

    public void setSiguienteManejador(Empleado siguienteManejador) {
        this.siguienteManejador = siguienteManejador;
    }

    // Este método procesa la solicitud o la pasa al siguiente
    public abstract void procesarSolicitud(SolicitudReembolso solicitud);
}