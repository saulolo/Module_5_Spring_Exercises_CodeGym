package org.education.spring.lesson07_SpringORMyJPA_part2;

public class OperacionesPorLotes {

    public static void main(String[] args) {

        System.out.println("-------------- Operaciones por lotes de Spring JDBC --------------");
        /*La mayoría de los controladores JDBC proporcionan mejoras de rendimiento al agrupar varias llamadas a la
        misma declaración compilada. Al agrupar las actualizaciones en lotes, limita el número de viajes de ida y vuelta
        a la base de datos.
        * */

        System.out.println("-------------- Acceso a datos a través del mapeo relacional de objetos (ORM) --------------");
        /* Spring Framework admite la integración con Java Persistence API (JPA) y admite Hibernate nativo para recursos
        gestión, implementación de objetos de acceso a datos (DAO) y estrategia de transacciones. Por ejemplo, Hibernate
        tiene soporte de primera clase con varias funciones útiles de IoC que resuelven muchos problemas comunes de
        integración de Hibernate. Puede configurar todas las funciones admitidas para las herramientas de mapeo OR
        (Object Relational) mediante la inyección de dependencia. Pueden participar en la gestión de transacciones y
        recursos de Spring, y corresponden a las jerarquías de excepciones y transacciones DAO escritas de Spring.
        El estilo de integración recomendado es codificar DAO en lugar de simples API de Hibernate o JPA.
        * */

    }
}
