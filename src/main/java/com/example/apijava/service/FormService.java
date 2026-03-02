/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 5B: LÓGICA DE NEGOCIO (SERVICIOS)
 * =========================================================================
 * 5.- AQUI LO QUE HACE: Inyecta FormRepository. Define las reglas de qué pasa
 *     cuando se envía un nuevo form o se quieren consultarlos. Es el cerebro medio.
 * 
 * Paso Anterior: 4B.- FormRepository.java.
 * Paso Siguiente: 6B.- FormController.java (El puente web final hacia Internet).
 * =========================================================================
 */
package com.example.apijava.service;

import com.example.apijava.model.Form;
import com.example.apijava.repository.FormRepository;
import org.springframework.stereotype.Service;

/**
 * @Service: Anotación de lógica de negocio y encapsulación.
 *           Aisla cómo la aplicación tramita las acciones o requisitos y hace
 *           que el controlador no se integre desmesuradamente con las
 *           dependencias DAO (Datos).
 *           Con esto creamos un eslabón importante y seguro en el Modelo C-S-R
 *           (Controller - Service - Repository).
 */
@Service
public class FormService {

    // Instancia inyectable al repositorio de formularios de base de datos.
    private final FormRepository formRepository;

    /**
     * El inyector Constructor oficial.
     * Spring instanciará una versión falsa/proxy de Interfaz FormRepository y te lo
     * entregará como argumento ya utilizable.
     */
    public FormService(FormRepository formRepository) {
        this.formRepository = formRepository;
    }

    /**
     * Toma el formulario web recién llenado en el DTO, invoca a JPA y lo salva
     * formalmente como entidad persistente.
     */
    public Form submitForm(Form form) {
        return formRepository.save(form);
    }

    /**
     * Con esto simplemente cuentas las entradas SQL equivalentes generadas
     * transparentemente:
     * Tras bambalinas hace "SELECT count(*) FROM form".
     */
    public long countForms() {
        return formRepository.count();
    }

    /**
     * Ejecuta consulta de lectura sin filtros. Genera: "SELECT * FROM form" a nivel
     * PostgreSQL
     * y las transforma desde SQL nativo puro hacia una lista Java bien empaquetada
     * con entidades de Form Listadas.
     */
    public java.util.List<Form> getAllForms() {
        return formRepository.findAll();
    }
}
