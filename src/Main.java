public class Main {
    public static void main(String[] args) {
        IDS ids1=new IDS("IDS Central", "UDLA", "Udla123", 100);
        Antivirus av1=new Antivirus("Defender","servidor","Serv",50);
        System.out.println(ids1.detectarIntrusion());
        System.out.println(av1.escanearSistema());

        System.out.println("IDS: "+ids1.mostrarInformacion());
        System.out.println("Antivirus: "+av1.mostrarInformacion());
        av1.nombreSistema="Karspersky";
        System.out.println("Antivirus: "+av1.mostrarInformacion());

        SistemaMonitoreo sm=new SistemaMonitoreo("Genesis", "Data Center","hola");
        System.out.printf(sm.iniciarMonitoreo());
    }
}
