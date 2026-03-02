/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 5A: LÓGICA DE NEGOCIO (SERVICIOS)
 * =========================================================================
 * 5.- AQUI LO QUE HACE: Carga en memoria la lógica "pesada" (como encriptar 
 *     la contraseña). Pide a Spring que le entregue el UserRepository creado en 
 *     el paso anterior para guardar usuarios reales.
 * 
 * Paso Anterior: 4A.- UserRepository.java (Conexiones de DB preparadas).
 * Paso Siguiente: 6A.- AuthController.java y UserController.java (Las URLs web).
 * =========================================================================
 */
package com.example.apijava.service;

import com.example.apijava.model.User;
import com.example.apijava.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * @Service: Esta anotación le indica a Spring que esta clase contiene Lógica de
 *           Negocio (Business Logic).
 *           Se escanea automáticamente durante el arranque de la aplicación y
 *           se registra como un "Bean" (componente único) en el contenedor de
 *           Spring.
 *           ¿Por qué usarla en vez de simplemente instanciarla con un 'new
 *           UserService()'?
 *           Al delegar su creación a Spring, podemos usar Inyección de
 *           Dependencias (Dependency Injection) para
 *           recibir sin problemas componentes pesados u ocultos, como
 *           repositorios (conexión a DB) o encriptadores.
 */
@Service
public class UserService {

    // Dependencias declaradas como 'final' garantizan que no puedan ser modificadas
    // durante la ejecución por error de nadie.
    // Serán resueltas a través del constructor.
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Constructor de la clase (Inyección de Dependencias por Constructor).
     * Esta es la arquitectura más deseada y limpia a la fecha; antes se solía
     * abusar de @Autowired encima de las variables previas.
     * Spring automáticamente te auto-inyecta implementaciones para arrancar este
     * servicio.
     */
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Método para registrar un usuario de forma segura.
     * Recibe de la capa Controladora (la web) un objeto usuario que viene en texto
     * plano (con una contraseña no cifrada que el tipo humano escribió).
     */
    public User registerUser(User user) {
        // Encripta la contraseña usando el bean PasswordEncoder (que configuramos como
        // algoritmo hash de BCrypt más adelante de la Configuración).
        // A nivel teórico y práctico en el mundo del desarrollo web profesional, NUNCA
        // debes guardar en un sistema productivo una contraseña sin hashing o podrías
        // ser sujeto legal implicado del robo de las cuentas y sufrir un problema
        // gigante y vergonzoso en base de datos.
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Delega la operación final 'guardar en BD' a la capa inferior de tipo
        // persistencia, el Repositorio. Devuelves el nuevo usuario ya insertado con
        // 'ID' existente.
        return userRepository.save(user);
    }

    /**
     * Devuelve el total numérico de usuarios registrados invocando el método nativo
     * count() heredado en el Repositorio desde JpaRepository.
     */
    public long countUsers() {
        return userRepository.count();
    }
}
