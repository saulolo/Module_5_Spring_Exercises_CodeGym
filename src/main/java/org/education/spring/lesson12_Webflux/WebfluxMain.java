package org.education.spring.lesson12_Webflux;

public class WebfluxMain {

    public static void main(String[] args) {

        System.out.println("=== Nucleo Reactivo ===");
        /*Hay dos niveles de soporte para manejar solicitudes del servidor:
        - HttpHandler: contrato básico para manejar solicitudes HTTP con E/S sin bloqueo y devolución de llamada según
        Reactive Streams de especificación, así como adaptadores para Reactor Netty, Undertow, Tomcat, Jetty y cualquier
        contenedor Servlet 3.1+.
        - WebHandler API: una API ligeramente superior nivel web Una API de propósito general para procesar solicitudes,
        sobre la cual se construyen modelos de programación específicos, como controladores anotados y puntos finales
        funcionales
        * */

        System.out.println("=== Spring Webflux ===");
        /* Primavera WebFlux contiene WebFlux.fn, un modelo de programación funcional liviano en el que se utilizan
        funciones para enrutar y procesar solicitudes, y los contratos están diseñados para ser inmutables.
        Es una alternativa al modelo de programación basado en anotaciones, pero por lo demás funciona de la misma
        manera que Reactive Core.*/


    }
}
