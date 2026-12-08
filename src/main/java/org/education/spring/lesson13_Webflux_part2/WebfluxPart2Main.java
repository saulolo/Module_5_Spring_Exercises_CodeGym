package org.education.spring.lesson13_Webflux_part2;

public class WebfluxPart2Main {

    public static void main(String[] args) {

        System.out.println("=== Tecnologías de presentación ===");

        System.out.println("== Thymeleaf ==");
        /* Thymeleaf es un moderno motor de plantillas Java del lado del servidor que enfatiza las plantillas HTML
        naturales que se pueden obtener una vista previa en el navegador con un doble clic, lo cual es muy útil cuando
        usted mismo trabaja en plantillas de interfaz de usuario (por ejemplo, diseñador) sin la necesidad de un servidor
        en funcionamiento. Tambien tiene soporte de integración para trabajar con Webflux
        */

        System.out.println("== FreeMarker ==");
        /* es un motor de plantillas para generar cualquier tipo de salida de texto desde HTML a correo electrónico y más.
        Spring Framework tiene integración incorporada para usar Spring WebFlux con plantillas de FreeMarker.
        */

        System.out.println("== JSON y XML ==");
        /* Por razones de coherencia del contenido, es útil poder alternar entre mostrar un modelo con una plantilla en
        HTML u otros formatos (como JSON o XML), en función del tipo de contenido solicitado por el cliente.
         */


    }
}
