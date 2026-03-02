/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 3A: MAPEO DE BASE DE DATOS (MODELOS)
 * =========================================================================
 * 3.- AQUI LO QUE HACE: Spring lee las @Entity y, gracias a Hibernate, 
 *     prepara tu estructura de tablas (como la tabla 'users') en PostgreSQL
 *     antes de que comiencen las consultas o lógicas.
 * 
 * Paso Anterior: 2.- SecurityConfig.java (Configuraciones iniciales cargadas).
 * Paso Siguiente: 4A.- UserRepository.java (Para conectarse a la tabla Users).
 * =========================================================================
 */
package com.example.apijava.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * @Entity: Es una anotación de JPA (Java Persistence API). Le indica al sistema
 *          (como Hibernate)
 *          que la clase 'User' es una entidad y debe ser mapeada a una tabla en
 *          la base de datos relacional.
 *          Se incluyó para que podamos guardar y recuperar usuarios como
 *          objetos en el código en lugar de tratar con SQL puro.
 * 
 * @Data: Es una anotación de la librería Lombok. En tiempo de compilación,
 *        genera automáticamente
 *        el código repetitivo: getters, setters, los métodos toString(),
 *        equals(), hashCode() y un constructor requerido.
 *        Se incluyó para hacer la clase más limpia, fácil de leer y evitarnos
 *        escribir docenas de líneas de métodos estándar.
 * 
 * @Table(name = "users"): Permite especificar explícitamente el nombre real de
 *             la tabla en PostgreSQL.
 *             Se usó 'users' (en plural) porque la palabra 'user' puede ser una
 *             palabra reservada del sistema en muchas bases de datos,
 *             lo que traería conflictos si no se nombra correctamente.
 */
@Entity
@Data
@Table(name = "users")
public class User {

    /**
     * @Id: Define que este atributo (id) será la Clave Primaria (Primary Key) de la
     *      tabla 'users'.
     * @GeneratedValue(strategy = GenerationType.IDENTITY): Le dice a JPA que el
     *                          valor de este ID
     *                          no lo asignaremos nosotros; será generado
     *                          automáticamente por la base de datos de manera
     *                          autoincremental
     *                          (por ejemplo, un tipo SERIAL en PostgreSQL).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @Column(unique = true): Esta anotación de JPA configura la columna en base de
     *                datos
     *                para que imponga una restricción de "único" (UNIQUE).
     *                Se incluyó para asegurar que no existan múltiples usuarios
     *                registrados con el mismo correo electrónico.
     */
    @Column(unique = true)
    private String email;

    // Campo para guardar la contraseña. Como no tiene anotaciones especiales,
    // será mapeado a una columna VARCHAR llamada 'password' directamente.
    // La teoría de seguridad nos dicta que NUNCA se guarda en texto plano, por lo
    // que este campo guardará un Hash (ejem: BCrypt).
    private String password;
}
