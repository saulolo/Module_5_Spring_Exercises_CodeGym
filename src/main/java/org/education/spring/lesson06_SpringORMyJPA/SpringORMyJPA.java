package org.education.spring.lesson06_SpringORMyJPA;

public class SpringORMyJPA {

    public static void main(String[] args) {

        System.out.println("-------------- Gestión de Transacciones --------------");
        /* Spring Framework proporciona una abstracción consistente para la gestión de transacciones que proporciona los
        siguientes beneficios:
        - Modelo de programación coherente para varias API de transacciones, como Java Transaction API (JTA), JDBC,
        Hibernate y Java Persistence API (JPA).
        - Soporte para la gestión de transacciones declarativas.
        - API simplificada para la gestión de transacciones programáticas en lugar de API de transacciones complejas como JTA.
        - Excelente integración con las abstracciones de acceso a datos de Spring.
        * */

        System.out.println("-------------- Spring Data JDBC --------------");
        /*Los beneficios de la abstracción JDBC de Spring Framework quizás se demuestren mejor a través de la secuencia
        de pasos que se describen en la siguiente tabla. La tabla muestra qué tareas maneja Spring y cuáles tienes que
        resolver.
        Acción	                                                        Spring	              Yo
        Definición de parámetros de conexión.                                                 X
        Abrir una conexión.                                             X
        Configuración de una declaración SQL.                                                 X
        Declarar parámetros y proporcionar valores de parámetros                              X
        Preparación y ejecución de la declaración.                      X
        Configure un bucle para recorrer los resultados (si los hay).   X
        Ejecutar el trabajo para cada iteración.                                               X
        Manejar cualquier excepción.                                    X
        Trabajar con transacciones.                                     X
        Cerrar la conexión, la declaración y el conjunto de resultados. X

        Spring Framework se encarga de todas las tareas de bajo nivel que hacen que trabajar con la API JDBC sea tan tedioso.


        * */
    }
}
