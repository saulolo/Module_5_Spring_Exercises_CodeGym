package org.education.spring.lesson04_SpringAppBajoElCapo2;

public class BajoElCapo2 {

    public static void main(String[] args) {

        System.out.println("-------------- Configuración de contenedor basada en anotaciones --------------");
        /*¿Son las anotaciones mejores que XML para configurar Spring?
        La introducción de la configuración basada en anotaciones ha planteado la cuestión de si este enfoque es "mejor"
        que el enfoque XML. Respuesta corta: "Depende de la situación". La respuesta larga es que cada enfoque tiene sus
        pros y sus contras y, por regla general, corresponde al desarrollador decidir qué estrategia le conviene mejor.
        Debido a la forma en que se definen, las anotaciones proporcionan mucho contexto en su declaración, lo que
        permite una configuración más breve y concisa. Sin embargo, XML hace un gran trabajo al vincular componentes sin
        afectar su código fuente y sin tener que recompilarlos. Algunos desarrolladores prefieren mantener la herramienta
        de enlace cerca del código fuente, mientras que otros argumentan que las clases anotadas ya no son POJO y que la
        configuración se vuelve descentralizada y más difícil de controlar.

        Independientemente de la elección, Spring puede proporcionar ambos estilos e incluso mezclarlos. Vale la pena
        señalar que, gracias a la opción JavaConfig, Spring le permite usar anotaciones de forma no invasiva sin afectar
        el código fuente de los componentes de destino y que, desde la perspectiva de las herramientas
        * */

        System.out.println("-------------- @Bean --------------");
        /*La anotación @Bean se utiliza para indicar que El métod crea una instancia, configura e inicializa un nuevo
        objeto que será administrado por el contenedor Spring IoC. Para aquellos familiarizados con la configuración
        XML <beans/> de Spring, la anotación @Bean juega el mismo papel que el elemento <bean/>. Puede utilizar métodos
        anotados @Bean con cualquier anotación @Component de Spring. Sin embargo, se usan con mayor frecuencia con beans
        anotados con @Configuration.

        Anotar una clase con @Configuration indica que su propósito principal es ser un Definiciones de beans de origen.
        Además, las clases anotadas con @Configuration le permiten definir dependencias entre beans llamando a otros
        métodos @Bean en la misma clase.
        * */

        System.out.println("-------------- Spring Validation --------------");
        /*Hay ventajas y desventajas de tratar la validación como lógica de negocios, y Spring ofrece reglas de diseño
        para la validación (y el enlace de datos) que no excluyen ninguna de las dos. En particular, la validación no
        debe estar vinculada a la capa web, debe ser fácilmente localizable y debe ser posible conectar cualquier
        validador disponible. Dados estos requisitos, Spring proporciona un contrato Validator, que es básico y se puede
        utilizar en todos los niveles de la aplicación.
         */

        System.out.println("-------------- Validación de Java Bean --------------");
        /*Bean Validation proporciona una forma común de comprobar la validez declarando restricciones y metadatos para
        aplicaciones Java. Para usarlo, debe anotar las propiedades del modelo de dominio con restricciones de validación
        declarativa, que luego el tiempo de ejecución aplica. Hay restricciones integradas, pero también puede definir
        sus propias restricciones.
        */
    }
}
