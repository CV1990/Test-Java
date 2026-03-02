/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 6B: EXPONIENDO A INTERNET (CONTROLADORES)
 * =========================================================================
 * 6.- AQUI LO QUE HACE: Deja abiertas las rutas en /api/form para que puedan
 *     llegar solicitudes HTTP o de Postman para crear un form o consultarlos.
 *     Manda la información al FormService.
 * 
 * Paso Anterior: 5B.- FormService.java.
 * Paso Siguiente: FIN - El servidor se queda de guardia escuchando (Listening).
 * =========================================================================
 */
package com.example.apijava.controller;

import com.example.apijava.model.Form;
import com.example.apijava.service.FormService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @RestController: Nos crea capa visual-servidor Rest a base de Data tipo JSON
 *                  pura sin páginas enteras ni renders HTML complejos.
 *                  @RequestMapping("/api/form"): Escucha las urls de un dominio
 *                  con ese path prefixado. Ej: api.tuservidor.com/api/form
 */
@RestController
@RequestMapping("/api/form")
public class FormController {

    // Invocamos como dependecia el modulo y servicio especifico de Lógica del Form
    private final FormService formService;

    public FormController(FormService formService) {
        this.formService = formService;
    }

    /**
     * @PostMapping (sin string adjunto adicional): Implica que ataca sencillamente
     *              y directo la base prefijada /api/form con el método enrutador
     *              POST mediante red HTTP del navegador.
     * @RequestBody: Desensambla JSON para el POJO (clase ordinaria form). Pojo es
     *               que extrae todos los keys de la petición para transformarlo con
     *               un setter o constructor a datos de RAM en lenguaje java puro y
     *               duro.
     */
    @PostMapping
    public ResponseEntity<Form> submitForm(@RequestBody Form form) {
        return ResponseEntity.ok(formService.submitForm(form));
    }

    /**
     * @GetMapping("/count"): Redirección a url: /api/form/count cuando inviertan
     * método por GET.
     * El GET en semántica nativa del Internet debe ser empleado si el cliente está
     * solo obteniendo y consultando datos o búsquedas pero NUNCA afectando
     * información vital del lado back-end permanentemente de lado de base datos, y
     * este devuelve al front en JSON el "Número en cuenta de tu tabla SQL".
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countForms() {
        return ResponseEntity.ok(formService.countForms());
    }

    /**
     * @GetMapping sin variables adentro, captura cualquier Petición tipo GET
     *             (búsqueda sin filtro y de lectura simple) hacia el nodo raíz de
     *             api/form.
     *             Retorna y escupe sobre el puerto de respuesta JSON todo lo
     *             encapsulado como tu colección de arreglos, como [ {form 1},
     *             {form2} ] por estar usando lista Java como ResponseEntity ok Type
     *             paramétrico.
     */
    @GetMapping
    public ResponseEntity<java.util.List<Form>> getAllForms() {
        return ResponseEntity.ok(formService.getAllForms());
    }
}
