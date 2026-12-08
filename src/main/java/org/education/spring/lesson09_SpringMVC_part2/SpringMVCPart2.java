package org.education.spring.lesson09_SpringMVC_part2;

public class SpringMVCPart2 {

    public static void main(String[] args) {

        System.out.println("-------------- @Controller y @RestController --------------");
        /* Spring MVC proporciona un modelo de programación basado en anotaciones, donde los componentes @Controller y
        @RestController usan anotaciones para expresar asignaciones de consultas, entradas de consultas, manejo de
        excepciones y más. . Los controladores anotados tienen firmas de métodos flexibles y no es necesario ampliar las
        clases base ni implementar interfaces específicas.

        @RestController es una anotación compuesta que a su vez está metaanotada con las anotaciones @Controller y
        @ResponseBody para indicar el controlador, cada una métod que hereda la anotación @ResponseBody a nivel de tipo
        y, por lo tanto, escribe directamente en el cuerpo de la respuesta en lugar de reconocer la vista y representarla
        usando una plantilla HTML.
        * */

        System.out.println("-------------- @RequestMapping --------------");
        /*Tú Puede usar la anotación @RequestMapping para asignar solicitudes a métodos de controlador. Tiene varios
        atributos para hacer coincidir por URL, métod HTTP, parámetros de solicitud, encabezados, encabezados y tipos de
        datos. Puede usarlo a nivel de clase para expresar asignaciones generales o a nivel de métod para limitarlo a
        una asignación de punto final específica.

        También hay opciones específicas del métod HTTP para acortar el @RequestMapping anotación:
        - @GetMapping
        - @PostMapping
        - @PutMapping
        - @DeleteMapping
        - @PatchMapping

        Las abreviaturas son anotaciones personalizadas que se especifican porque, quizás, la mayoría de los métodos del
        controlador deben asignarse a un métod HTTP específico en lugar de utilizar la anotación @RequestMapping, que
        se asigna a todos los métodos HTTP de forma predeterminada. Para expresar asignaciones comunes a nivel de clase
        aún se requiere @RequestMapping.
        * */

        System.out.println("-------------- Patrones URI --------------");
        /*Métodos anotado con @RequestMapping se puede asignar utilizando patrones de URL
        con PathPatterns:
        Algunos ejemplos de plantillas:
        - "/resources/ima?e.png " - coincide con un carácter en el segmento de ruta
        - "/resources/*.png" - coincide con cero o más caracteres en segmento de ruta
        - "/resources/**" – coincide con múltiples segmentos de ruta
        - "/projects/{project}/versions" – coincide con el segmento de ruta y lo escribe como una variable
        - "/projects/{ proyecto:[a-z]+}/versions" – emparejar y capturar una variable usando una expresión regular

        Se puede acceder a las variables URI capturadas usando una anotación @PathVariable

        * */

    }
}
