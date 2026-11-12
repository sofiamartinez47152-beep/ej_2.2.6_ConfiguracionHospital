public class Main {
    public static void main(String[] args){
        System.out.println("PRUEBA DE CONFIGURACION GENERAL DEL HOSPITAL.\n");
        //Obtenemos la configuración desde el módulo de "Recepción" por primera vez
        System.out.println("- Solicitando configuración desde Módulo de Recepción:");
        ConfiguracionHospital recepcion = ConfiguracionHospital.getInstance();
        //Obtenemos la configuración desde el módulo "Consultorios" después
        System.out.println("- Solicitando configuración desde Módulo de cosultorios:");
        ConfiguracionHospital consultorios = ConfiguracionHospital.getInstance();
        //Demostramos de que las consultas posteriores no construyen nuevas instancias
        System.out.println("\n[Demostración del Patrón Singletón]:");
        System.out.println("¿Recepción y Consultorios apuntan al mismo objeto?: " +(recepcion == consultorios));
        //Mostramos el estado inicial desde el módulo Recepción
        recepcion.mostrarConfiguracion("Recepción");
        //Modificamos un parámetro desde el módulo de Recepción
        System.out.println("\n[Modificando parámetros desde Recepción...]");
        recepcion.setDuracionTurnoMinutos(20);
        recepcion.setHorarios("07:30", "21:00");
        //Verificamos que el cambio se refleje en el módulo de Consultorios
        consultorios.mostrarConfiguracion("Consultorios");
        //Probamos las restricciones técnicas como valores inválidos
        System.out.println("\n[Probando validaciones de seguridad]:");
        recepcion.setDuracionTurnoMinutos(-15);//Debería rechazarlo por ser negativo
        recepcion.setHorarios("18:00", "08:00");//Debería rechazarlo porque el cierre no es posterior al de apertura
    }
}
