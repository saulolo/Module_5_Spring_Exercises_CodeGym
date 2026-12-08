package org.education.spring.lesson05_AOP;

public class SpringAOP {

    public static void main(String[] args) {

        System.out.println("-------------- Spring AOP --------------");
        /*La unidad clave de modularidad en OOP es la clase, mientras que en AOP la unidad de modularidad es el aspecto.
        Los aspectos permiten una organización modular de funcionalidad (como la gestión de transacciones) que abarca
        múltiples tipos y objetos. (En la literatura de AOP, esta funcionalidad a menudo se denomina "transversal").

        Uno de los componentes clave de Spring es el marco AOP. Aunque el contenedor IoC de Spring es independiente de
        AOP (lo que significa que no tiene que usar AOP si no lo desea), AOP complementa Spring IoC, lo que resulta en
        una solución de middleware muy adecuada.

        Spring ofrece formas sencillas y con todas las funciones de escribir aspectos personalizados utilizando el
        enfoque basado en esquemas o el estilo de anotación @AspectJ. Ambos estilos admiten Advice completamente escrito
        y la capacidad de usar el lenguaje de corte AspectJ, pero aún usan Spring AOP para el enlace.
        AOP se utiliza en Spring Framework para:
        - Proporcionar servicios empresariales declarativos. El servicio más importante es la gestión de transacciones declarativas.
        - Permite a los usuarios implementar aspectos especiales, complementando el uso de POO con AOP.
        Es importante comprender que Spring AOP se basa en un proxy
        * */

        System.out.println("-------------- Soporte @AspectJ --------------");
        /*@AspectJ asume un estilo de declarar aspectos como clases regulares de Java anotadas con anotaciones.
         * */

        System.out.println("-------------- Anotaciones de seguridad nula --------------");
        /*Aunque Java no le permite expresar seguridad nula en su sistema de tipos, Spring Framework ahora incluye las
        siguientes anotaciones en el paquete org.springframework.lang para que pueda declarar API y campos en ser nulo
        seguro:
        - @Nullable: una anotación que indica que un determinado parámetro, valor de retorno o campo puede ser null.
        - @NonNull: una anotación que indica que un parámetro, valor de retorno o campo en particular no puede ser null
        (no es necesario para parámetros/valores de retorno y campos donde anotaciones se aplican) @NonNullApi y
        @NonNullFields respectivamente).
        - @NonNullApi: una anotación a nivel de paquete que declara un valor no nulo como la semántica predeterminada
        para parámetros y valores de retorno.
        - @NonNullFields: una anotación a nivel de paquete que declara un valor no nulo como la semántica predeterminada
        para los campos.
        */
    }
}
