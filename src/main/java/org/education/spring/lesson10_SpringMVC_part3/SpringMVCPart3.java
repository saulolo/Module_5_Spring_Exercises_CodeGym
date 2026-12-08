package org.education.spring.lesson10_SpringMVC_part3;

public class SpringMVCPart3 {

    public static void main(String[] args) {

        System.out.println("-------------- Reconocimiento de Representación --------------");
        /*Spring MVC define las interfaces ViewResolver y View que le permiten representar modelos en el navegador sin
        comprometerlo con una tecnología de presentación específica. ViewResolver proporciona una asignación entre los
        nombres de las vistas y las vistas reales. View se ocupa de preparar los datos antes de pasarlos a una tecnología
        de presentación específica.
        * */

        System.out.println("-------------- Tecnologías de presentación. Plantillas --------------");
        /*El uso de tecnologías de visualización en Spring MVC es conectable. Ya sea que decida utilizar Thymeleaf,
        plantillas de marcado Groovy, JSP u otras tecnologías, básicamente tod se reduce a cambios de configuración.
        Este capítulo describe las tecnologías de presentación integradas en Spring MVC. Asumiremos que ya estás
        familiarizado con la resolución de visualización.
        * */

        System.out.println("== Thymeleaf ==");
        /* Thymeleaf es un moderno motor de plantillas Java del lado del servidor que enfatiza las plantillas HTML
        naturales que se pueden previsualizar en el navegador con un doble clic, lo cual es muy conveniente cuando usted
        mismo trabaja en plantillas de interfaz de usuario (por ejemplo, como diseñador) sin la necesidad de un servidor
        en funcionamiento. Si es necesario reemplazar páginas JSP, Thymeleaf proporciona uno de los conjuntos de
        funciones más completos para facilitar dicha conversión. Thymeleaf se desarrolla y mantiene activamente
        * */

        System.out.println("== FreeMarker ==");
        /* Es un motor de plantillas para generar cualquier tipo de salida de texto desde HTML a correo electrónico, etc.
        Spring Framework tiene integración incorporada para usar Spring MVC con plantillas de FreeMarker.
        * */

    }
}
