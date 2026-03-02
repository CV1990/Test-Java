/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 4B: PUENTE DE DATOS (REPOSITORIOS)
 * =========================================================================
 * 4.- AQUI LO QUE HACE: Detecta la necesidad de interactuar con la tabla 'form',
 *     facilitando guardar o leer formularios de Postgres.
 * 
 * Paso Anterior: 3B.- Form.java (Entidad ya detectada y mapeada en DB).
 * Paso Siguiente: 5B.- FormService.java (Para escribir el negocio que controla estos datos).
 * =========================================================================
 */
package com.example.apijava.repository;

import com.example.apijava.model.Form;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * FormRepository: Capa DAO (Data Access Object) para nuestra entidad Form.
 * 
 * Al extender de JpaRepository le damos la capacidad a nuestra aplicación para
 * insertar, solicitar, actualizar y borrar (CRUD)
 * formularios en la base de datos sin escribir ni una sola linea de SQL.
 * 
 * Se ubicó en este paquete "repository" para aislar la manipulación de base de
 * datos en su propia capa,
 * como mandan las buenas prácticas de la arquitectura limpia de Spring (Layered
 * Architecture).
 */
public interface FormRepository extends JpaRepository<Form, Long> {
    // Al no necesitar filtros personalizados (como buscar formularios por un email
    // en específico por ahora),
    // la interfaz se queda vacía aprovechando todo lo que JpaRepository ya provee
    // nativo (como count(), save(), findAll()).
}
