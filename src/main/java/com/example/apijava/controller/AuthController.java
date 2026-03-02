/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 6A: EXPONIENDO A INTERNET (CONTROLADORES)
 * =========================================================================
 * 6.- AQUI LO QUE HACE: Los @RestController son lo último que arranca y se ata. 
 *     Abren las puertas ("endpoints") como /api/auth/register en el puerto 8080. 
 *     Cuando un usuario de React/Angular entra a esta red, llama directo al UserService.
 * 
 * Paso Anterior: 5A.- UserService.java (El cerebro que encripta ya está listo).
 * Paso Siguiente: FIN - La aplicación queda en espera indefinida de llamadas Frontend.
 * =========================================================================
 */
package com.example.apijava.controller;

import com.example.apijava.model.User;
import com.example.apijava.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @RestController: Esta es una de las anotaciones más importantes de Spring MVC
 *                  (Web).
 *                  Es una mezcla combinada de @Controller estándar (gestiona y
 *                  detecta llamadas a peticiones web) y de la
 *                  potente @ResponseBody.
 * @ResponseBody impone un paradigma claro y directo: todos los objetos o
 *               primitivas retornadas de métodos a esta misma clase, serán
 *               serializadas o transformadas
 *               en una representatividad basada en JSON (ideal para el Frontend
 *               o Apps Móviles) en el propio contenido Payload que salta hacia
 *               el que lo llame (No renderiza plantillas de servidor tipo
 *               Freemarker, puro JSON o XML puro rest).
 *
 *               @RequestMapping("/api/auth"): Como un puerto general, dice:
 *               "Todas los metodos alojados aquí compartirán el prefijo ruta
 *               web /api/auth".
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // Su variable encargada de comunicarse a otra capa donde está la inteligencia.
    // En este punto controlamos URLs nada mas.
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * @PostMapping("/register"): Detecta o enlaza verbos HTTP denominados POST
     * dirigidos especificamente a /api/auth/register de la red.
     * En el paradigma de desarrollo REST API, el método POST lo reservamos casi
     * como estándar unánime únicamente para Crear e Insertar registros hacia un
     * origen de almacenamiento backend o generar acciones alterativas inestables
     * dentro del servidor y estado global.
     * 
     * @RequestBody ('en el Cuerpo'): Es otra anotación fundamental. Exige al motor
     *              Spring Data Rest convertir o forzar de tipo dinámico, un JSON
     *              con forma física: "{'email': '...', 'password': '...' }"
     *              como a un bloque lógico interno en java para pasártelo a ti ya
     *              instanciado correctamente con todas sus propiedades y sub-datos
     *              dentro del objeto nuevo "User".
     * 
     *              'ResponseEntity<User>': Simplemente devuelve formalmente en
     *              status "200 Ok" hacia el exterior y anexas además como respuesta
     *              en el formato JSON final del Frontend una copia del usuario sin
     *              que deba re preguntarlo él otra vez.
     */
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        // Enlaza la llamada hacia el Service (Lógica de autenticación o cifrado de
        // contraseñas de las otras clases por supuesto)
        return ResponseEntity.ok(userService.registerUser(user));
    }
}
