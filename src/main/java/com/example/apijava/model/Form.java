/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 3B: MAPEO DE BASE DE DATOS (MODELOS)
 * =========================================================================
 * 3.- AQUI LO QUE HACE: Identifica que necesitas una tabla 'form' y expone
 *     sus columnas (nombre, correo, mensaje) para que la base de datos las entienda.
 * 
 * Paso Anterior: 2.- SecurityConfig.java (Carga de entorno).
 * Paso Siguiente: 4B.- FormRepository.java (Crear el puente de conexión a esta tabla).
 * =========================================================================
 * IMPLEMENTACIÓN JPA: Esta clase es un claro ejemplo de JPA en acción.
 * Las anotaciones @Entity, @Table, @Id y @GeneratedValue pertenecen al estándar JPA
 * (import jakarta.persistence.*). Ellas dictan cómo el objeto Java se convierte en
 * una fila de la tabla relacional en PostgreSQL.
 * =========================================================================
 */
package com.example.apijava.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * @Entity: Al igual que en la clase User, esto le dice al gestor de
 *          persistencia que esta clase se convertirá
 *          en una tabla de la base de datos y que cada instancia (objeto) de
 *          esta clase corresponde a una fila (registro) de la tabla.
 * 
 * @Table(name = "form"): Asegura explícitamente que la tabla se llame 'form'.
 *             Si no se incluye, Spring lo nombra por defecto 'form'.
 * 
 * @Data: De la librería Lombok. Nos provee inyección automática de getters,
 *        setters y otros métodos auxiliares sin ver código 'sucio'.
 */
@Entity
@Table(name = "form")
@Data
public class Form {

    /**
     * @Id: Clave primaria de la tabla form.
     * @GeneratedValue(strategy = GenerationType.IDENTITY): Indica que el motor de
     *                          base de datos se encargará de incrementar
     *                          el ID secuencialmente e insertarlo. (Mapea con la
     *                          columna SERIAL en PostgreSQL).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atributos de la clase que representarán las columnas de los campos que el
    // usuario llenará en el cliente (Frontend).
    // Spring Boot los convertirá de String en Java a tipos VARCHAR en PostgreSQL (o
    // TEXT si el framework considera el tamaño excesivo).
    private String nombre;
    private String correo;
    private String mensaje;
}
