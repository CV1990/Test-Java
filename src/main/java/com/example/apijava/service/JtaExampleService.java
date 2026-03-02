/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 5C: EJEMPLO DICTÁCTICO DE JTA (Java Transaction API)
 * =========================================================================
 * 5.- AQUI LO QUE HACE: Este es un servicio de EJEMPLO para demostrar cómo se 
 *     vería y para qué sirve JTA en la vida real.
 * 
 *     ¿Qué es JTA?
 *     Mientras JPA maneja transacciones en UNA sola base de datos (Ej. Postgres)...
 *     JTA coordina transacciones DISTRIBUIDAS entre MÚLTIPLES bases de datos o 
 *     sistemas (Ej. Postgres + Oracle + un Broker de Mensajes como Kafka).
 *     Garantiza el principio ACID (Todo o Nada) entre múltiples servidores.
 * 
 * Paso Anterior: 5B.- FormService.java
 * Paso Siguiente: 6A.- AuthController.java
 * =========================================================================
 */
package com.example.apijava.service;

import org.springframework.stereotype.Service;
// import jakarta.transaction.Transactional; // <-- Anotación clave de JTA

@Service
public class JtaExampleService {

    /*
     * CASO DE USO DE LA VIDA REAL PARA JTA:
     * Imagina que estás construyendo en Mercado Libre el sistema de compras.
     * Tienes dos bases de datos completamente separadas físicamente:
     * 1. DB_VENTAS (PostgreSQL en USA) -> Aquí guardas el Ticket de Compra.
     * 2. DB_INVENTARIO (Oracle en Brasil) -> Aquí descuentas el stock del iPhone.
     */

    // @Transactional(value = "jtaTransactionManager") // Le dices a Spring que use
    // JTA
    public void procesarCompraInternacional() throws Exception {
        try {
            // 1. Te conectas al Repositorio de Ventas (Postgres)
            // ventasRepository.save(nuevoTicketDeCompra);
            System.out.println("Guardando venta en DB de USA...");

            // 2. Te conectas al Repositorio de Inventarios (Oracle)
            // inventarioRepository.descontarStock("iPhone 15");
            System.out.println("Descontando stock en DB de Brasil...");

            // SI TODO SALE BIEN -> JTA hace "COMMIT" en ambas bases de datos al mismo
            // tiempo.

            // SIMULAMOS UN ERROR: El servidor en Brasil se apagó de golpe.
            // boolean servidorBrasilSeApago = true;
            // if (servidorBrasilSeApago) throw new RuntimeException("Error en Oracle!");

        } catch (Exception e) {
            // SI ALGO FALLA -> JTA hace "ROLLBACK" en AMBAS bases de datos automáticamente
            // (Borra el ticket en Postgres de USA para que no le cobren al cliente
            // porque no se le pudo descontar el inventario en Brasil).
            System.out.println("Haciendo Rollback de TODO por culpa de JTA...");
            throw e;
        }
    }
}
