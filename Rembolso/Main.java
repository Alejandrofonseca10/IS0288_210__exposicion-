public class Main {
    public static void main(String[] args) {
        
        Empleado cajero = new Cajero();
        Empleado supervisor = new Supervisor();
        Empleado gerente = new Gerente();

        // 2. Armar la cadena: Cajero -> Supervisor -> Gerente
        cajero.setSiguienteManejador(supervisor);
        supervisor.setSiguienteManejador(gerente);

        // 3. Hacer peticiones al PRIMER eslabón (Cajero)
        System.out.println("--- Caso 1 ---");
        SolicitudReembolso compra1 = new SolicitudReembolso(15, "Chocolate vencido");
        cajero.procesarSolicitud(compra1);

        System.out.println("\n--- Caso 2 ---");
        SolicitudReembolso compra2 = new SolicitudReembolso(75, "Cafetera defectuosa");
        cajero.procesarSolicitud(compra2);

        System.out.println("\n--- Caso 3 ---");
        SolicitudReembolso compra3 = new SolicitudReembolso(450, "Televisor roto");
        cajero.procesarSolicitud(compra3);
    }
}