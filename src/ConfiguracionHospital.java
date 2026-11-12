public class ConfiguracionHospital {
    //Atributo estático privado que almacena la única instancia
    private static ConfiguracionHospital instanciaUnica;
    //Atributos generales compartidos del hospital
    private String nombreInstitucion;
    private String horarioApertura;
    private String horarioCierre;
    private int duracionTurnoMinutos;

    //Constructor privado para evitar que usen 'new ConfiguracionHospital' afuera
    private ConfiguracionHospital(){
        //Asignamos valores iniciales a los atributos privados
        this.nombreInstitucion = "Hospital Saporiti";
        this.horarioApertura = "08:00";
        this.horarioCierre = "20:00";
        this.duracionTurnoMinutos = 30;//30 minutos
        System.out.println("[Sistema] Instancia de Configuración creada por primera vez (Inicialización diferida).");
    }
    //Metodo estático de acceso público con inicialización diferida
    public static ConfiguracionHospital getInstance(){
        //Si la instancia es nula nadie la creó todavía
        if (instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new ConfiguracionHospital();
        }
        //Devolvemos la instancia que se creó recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
    //Metodo para consultar parámetros generales
    public void mostrarConfiguracion(String moduloOrigen){
        System.out.println("\nCONFIGURACIÓN ACTUAL (Vista desde: " +moduloOrigen+ ")");
        System.out.println("- Institución: " +nombreInstitucion);
        System.out.println("- Horario de Atención: " +horarioApertura+ " a " +horarioCierre);
        System.out.println("- Duración de Turnos: " +duracionTurnoMinutos+ " minutos");
    }
    //Metodo para modificar el nombre del hospital
    public void setNombreInstitucion(String nombreInstitucion){
        this.nombreInstitucion = nombreInstitucion;
        System.out.println("[Actualización] Nombre del hospital modificado a: " +nombreInstitucion);
    }
    //Metodo para modificar los horarios asegurando que el cierre sea posterior a la apertura
    public void setHorarios(String apertura, String cierre){
        //Validación de formato de hora o comparación simple de cadenas estilo "HH:MM"
        if(apertura.compareTo(cierre) >= 0){
            System.out.println("Error: El horario de cierre debe ser posterior al de apertura.");
        }else{
            this.horarioApertura = apertura;
            this.horarioCierre = cierre;
            System.out.println("[Actualización] Horarios modificados con éxito: " +apertura+ " a " +cierre);
        }
    }
    //Metodo para modificar la duración de los turnos asegurando que sea un valor positivo
    public void setDuracionTurnoMinutos(int duracionTurnoMinutos){
        if(duracionTurnoMinutos <= 0){
            System.out.println("Error: La duración de los turnos debe ser un valor positivo.");
        }else{
            this.duracionTurnoMinutos = duracionTurnoMinutos;
            System.out.println("[Actualización] Duración de turnos modificada a: " +duracionTurnoMinutos+ " minutos.");
        }
    }
}