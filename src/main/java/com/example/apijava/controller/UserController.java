/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 6C: EXPONIENDO A INTERNET (CONTROLADORES)
 * =========================================================================
 * 6.- AQUI LO QUE HACE: Abre el URL /api/users/count usando la lógica
 *     del UserService que ya cargó en memoria en el pasado.
 * 
 * Paso Anterior: 5A.- UserService.java.
 * Paso Siguiente: FIN - Termina la inicialización y el servidor espera clientes.
 * =========================================================================
 */
package com.example.apijava.controller;

import com.example.apijava.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @RestController para definir una clase proveedora de datos web ubicada y
 *                 agrupada como Controlador exclusivo del módulo Usuario.
 *                 Mapeada inicialmente debajo del prefijo "api/users" para dar
 *                 órden a las URIs y saber quién maneja cada cosa en todo
 *                 nuestro Backend (ejm microservicios) por lo regular de
 *                 convenciones industriales de Spring.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Maneja llamadas GET explícitas por la red a "/api/users/count" indicando al
     * cliente que nos enviará una petición que él pide estadística y el navegador
     * nos la entrega, sin variables extra ocultas;
     * Una llamada envolvente a tipo envoltorio y genericos "ResponseEntity.ok
     * (...)" nos sirve y apoya con nuestro long empaquetando el HTTP CODE 200,
     * listo, el trabajo interno va derivado directamente a userService.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countUsers() {
        return ResponseEntity.ok(userService.countUsers());
    }
}
