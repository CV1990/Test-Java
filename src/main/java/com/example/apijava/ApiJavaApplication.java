/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 1: PUNTO DE ENTRADA PRINCIPAL
 * =========================================================================
 * 1.- AQUI LO QUE HACE: Este es el motor de arranque de toda la aplicación.
 *     Al correr este archivo, inicializa el servidor Tomcat de Spring Boot y 
 *     comienza a escanear todos los demás archivos para cargarlos en memoria.
 * 
 * Paso Anterior: Ninguno (Aquí inicia todo).
 * Paso Siguiente: 2.- SecurityConfig.java (Para montar la seguridad antes de que lleguen peticiones).
 * =========================================================================
 */
package com.example.apijava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication: Esta es una anotación de conveniencia (y súper
 *                         importante) que encapsula tres anotaciones en una:
 *                         1. @Configuration: Indica que esta clase puede
 *                         definir beans y configuraciones de Spring.
 *                         2. @EnableAutoConfiguration: Le dice a Spring Boot
 *                         que configure automáticamente el proyecto basándose
 *                         en las dependencias (por ejemplo, si ve el driver de
 *                         Postgres y Spring Data, activa JPA).
 *                         3. @ComponentScan: Le dice a Spring que busque
 *                         componentes, configuraciones, repositorios y
 *                         servicios en el paquete actual
 *                         ("com.example.apijava") y sus subpaquetes de forma
 *                         recursiva, inyectándolos en el contenedor de Spring.
 * 
 *                         ¿Por qué se incluyó aquí? Porque es el punto de
 *                         entrada principal donde arranca la aplicación Spring
 *                         Boot.
 */
@SpringBootApplication
public class ApiJavaApplication {

    public static void main(String[] args) {
        // SpringApplication.run() inicia toda la aplicación. Levanta el contexto de
        // Spring (el ApplicationContext)
        // e inicia el servidor web embebido (Tomcat por defecto en el puerto 8080) para
        // escuchar peticiones.
        SpringApplication.run(ApiJavaApplication.class, args);
    }

}
