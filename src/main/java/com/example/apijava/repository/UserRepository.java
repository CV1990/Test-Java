/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 4A: PUENTE DE DATOS (REPOSITORIOS)
 * =========================================================================
 * 4.- AQUI LO QUE HACE: Spring detecta que extiende de JpaRepository y crea
 *     automáticamente los códigos SQL por detrás (INSERT, SELECT, UPDATE) que 
 *     serán usados por el Modelo 'User'.
 * 
 * Paso Anterior: 3A.- User.java (Entidad ya mapeada en DB).
 * Paso Siguiente: 5A.- UserService.java (La lógica que llamará a estas consultas).
 * =========================================================================
 * IMPLEMENTACIÓN JPA: Aquí vemos otra pieza fundamental de JPA (Spring Data JPA).
 * Al heredar de JpaRepository, dejamos de escribir sentencias de JDBC planas.
 * El framework JPA automáticamente provee las transacciones y las consultas detrás de escena.
 * =========================================================================
 */
package com.example.apijava.repository;

import com.example.apijava.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * UserRepository: Esta es la capa de acceso a datos (Patrón Repository).
 * En lugar de programar consultas SQL manualmente con JDBC, usamos Spring Data
 * JPA.
 * 
 * ¿Por qué no usamos @Repository aquí?
 * De manera implícita, todas las interfaces de Spring que heredan de
 * JpaRepository reciben automáticamente
 * implementaciones reales en tiempo de ejecución creadas por Spring y son
 * elevadas como "Beans" gestionados (componentes de Spring).
 * 
 * Extiende JpaRepository<User, Long>:
 * - 'User' indica la tabla o Entidad a la que está atada este repositorio.
 * - 'Long' es el tipo de dato que tiene la Llave Primaria (Id) de la Entidad
 * User.
 * Heredar esto te regala métodos listos para usar como save(), findById(),
 * delete(), findAll().
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Query Methods (Métodos de consulta de Spring Data):
     * Spring tiene una "inteligencia sintáctica". Al nombrar un método empezando
     * con "findBy" seguido del
     * nombre exacto de la propiedad ("Email"), él solo transfiere la lógica a la
     * consulta SQL por detrás:
     * "SELECT * FROM users WHERE email = :email"
     * 
     * Devuelve Optional<User>: Optional es un objeto que puede o NO contener un
     * valor nulo. Es excelente práctica
     * para consultar cosas en la BD para evitar los temidos "NullPointerException"
     * si es que el correo buscado no existe en BD.
     */
    Optional<User> findByEmail(String email);
}
