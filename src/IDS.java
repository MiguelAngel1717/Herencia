public class IDS extends SistemaMonitoreo{
    private int intentosIntrusion;

    public IDS(String nombre, String ubicacion, String clave, int intentos){
        super(nombre,ubicacion,clave);
        intentosIntrusion=intentos;

    }

    public String detectarIntrusion(){
        return nombreSistema+" detectó"+intentosIntrusion+"intentos de intrusión";

    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion()+" Cantidad de intentos de intrusion"+intentosIntrusion+"\n";

    }
}
