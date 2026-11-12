# Ejercicio 2.2.6 - Configuración General de un Hospital
## Contexto del Problema
- Un hospital utiliza una aplicación administrativa con módulos de recepción y consultorios. Ambos necesitan consultar el nombre de la institución, el horario de atención y la duración predeterminada de los turnos. Las configuraciones independientes provocan diferencias entre las pantallas.
## Objetivo
- Aplicar Singleton con inicialización diferida para compartir parámetros generales de una aplicación.
### Requisitos funcionales:
* Consultar y modificar el nombre del hospital, el horario de apertura y cierre y la duración de los turnos.
* Acceder a los parámetros desde recepción y consultorios.
* Reflejar los cambios inmediatamente en ambos módulos.
### Restricciones técnicas:
* La instancia debe crearse únicamente cuando se solicite por primera vez.
* La clase debe impedir su instanciación directa desde los módulos.
* La duración de los turnos debe ser positiva y el horario de cierre posterior al de apertura.
* Se debe demostrar que las consultas posteriores no construyen nuevas instancias.
# Salida por Consola
<img width="1013" height="572" alt="image" src="https://github.com/user-attachments/assets/ed934fdc-8119-46d8-bbee-51aca5a06b95" />
<img width="1016" height="140" alt="image" src="https://github.com/user-attachments/assets/022a0277-de91-4c50-880e-4c4749c77ffd" />
