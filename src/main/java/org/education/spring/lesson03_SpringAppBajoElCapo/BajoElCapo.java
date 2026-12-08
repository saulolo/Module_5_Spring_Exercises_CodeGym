package org.education.spring.lesson03_SpringAppBajoElCapo;

public class BajoElCapo {

    public static void main(String[] args) {

        System.out.println("-------------- Spring Bean --------------");
        /* Es una  aplicación en capas (controladores, servicios, DAO, DTO).
        */

        System.out.println("-------------- Inyección de Dependencias --------------");
        /* La inyección de dependencia (DI) es el proceso mediante el cual los objetos definen sus dependencias
        (es decir, otros objetos sobre los que operan) únicamente a través de argumentos del constructor, argumentos del
        métod de fábrica o propiedades que se establecen en una instancia del objeto después de su creación.

        El código se vuelve más limpio gracias al principio DI, y la separación es más eficiente si a los objetos se les
        asignan sus propias dependencias. El objeto no busca sus dependencias y no conoce la ubicación o clase de las
        dependencias. Como resultado, las clases se vuelven más fáciles de probar, especialmente si las dependencias
        están en interfaces o clases base abstractas, lo que permite usar implementaciones de una función auxiliar u
        objeto simulado en pruebas unitarias.
        */

        System.out.println("-------------- Proceso de resolución de dependencia --------------");
        /*El contenedor resuelve las dependencias de beans de la siguiente manera:
        - ElApplicationContext se crea e inicializa utilizando metadatos de configuración que describen todos los beans.
        Los metadatos de configuración se pueden especificar mediante XML, código Java o anotaciones.
        - Para cada bean, sus dependencias se expresan como propiedades, argumentos del constructor o argumentos del
        métod de fábrica estático (si usa uno en lugar de un constructor normal). Estas dependencias se proporcionan al
        bean cuando realmente se crea.
        - Cada argumento de propiedad o constructor representa una definición real de un valor que se establecerá, o una
        referencia a otro bean en el contenedor.
        - Cada argumento de propiedad o constructor que es un valor se convierte del formato especificado al tipo real
        de esa propiedad o argumento de constructor. De forma predeterminada, Spring puede convertir un valor
        proporcionado en formato de cadena a todos los tipos integrados, como int, long, String, booleano y así
        sucesivamente.

        Ámbitos de visibilidad de beans
        Scope	                Description
        singleton object        (Predeterminado) Aplica el alcance de una única definición de bean a una única instancia
                                de objeto para cada contenedor Spring IoC.
        prototype               Aplica el alcance de una única definición de bean a cualquier número de instancias de
                                objetos.
        request                 Aplica el alcance de una única definición de bean al ciclo de vida de una única solicitud
                                HTTP. Por lo tanto, para cada nueva solicitud HTTP, se crea una nueva instancia de bean
                                basada en una única definición de bean. Válido solo en el contexto del ApplicationContext
                                compatible con la web del marco Spring.
        session                 Aplica el alcance de una única definición de bean para el ciclo de vida HTTP Session.
                                Válido solo en el contexto del ApplicationContext compatible con la web del marco Spring.
        application             Aplica el alcance de una única definición de bean al ciclo de vida de ServletContext.
                                Válido solo en el contexto del ApplicationContext compatible con la web del marco Spring.
        websocket               Aplica el alcance de una única definición de bean para el ciclo de vida de WebSocket.
                                Válido solo en el contexto del ApplicationContext compatible con la web del marco Spring.


         */
    }
}
