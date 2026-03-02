/*
 * =========================================================================
 * FLUJO DE ARRANQUE - PASO 2: CONFIGURACIÓN GLOBAL (SEGURIDAD Y CORS)
 * =========================================================================
 * 2.- AQUI LO QUE HACE: Spring lee las clases marcadas con @Configuration 
 *     inmediatamente después de arrancar, para interceptar las reglas del servidor 
 *     (Como quién tiene acceso público y quién requiere contraseñas).
 * 
 * Paso Anterior: 1.- ApiJavaApplication.java (Inicializador de Spring).
 * Paso Siguiente: 3.- Modelos/Entidades (User.java y Form.java para mapear la BD).
 * =========================================================================
 */
package com.example.apijava.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/**
 * @Configuration: Esta anotación le informa al complejo contenedor de Inversión
 *                 de Control nativo central principal (IoC o Core Context Core
 *                 de Spring)
 *                 que aquí no hay Modelos ni Servicios sino un documento
 *                 fundamental para su comportamiento del contexto (como Beans
 *                 "Cambiables" desde los instanciadores anotados "@Bean" abajo
 *                 de sus lineas que configuran librerías de terceros con sus
 *                 interfaces expuestas o filtros Web configurables).
 * 
 * @EnableWebSecurity: Activa y despierta de su estado de encriptación todo el
 *                     soporte oculto pasivo pero potente de las grandes
 *                     librerías de "Spring Security 6 y posteriores".
 *                     De la forma antigua todo era XML, hoy, con la forma
 *                     purista configurativa por clases la encendemos con esta
 *                     magia en la clase para poder proteger de intrusos la base
 *                     de las Peticiones sin Loguearse / sin Jwt.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * @Bean: Genera componentes y las "envuelve", como la seguridad de Spring, en
     *        un objeto estancado (Singleton) en RAM y las registra activas para
     *        cuando haga falta usarse en Inversión u otras facetas dependientes.
     *        Aquí, genera un SecurityFilterChain, interceptando peticiones del
     *        sistema operativo (del socket del puerto 8080 del Web Server local
     *        como Tomcat que vimos en el pom.xml).
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // .cors().configurationSource: Configuramos que recursos externos por internet
                // o en un puerto local como 3000 Front-End en la Red local
                // sean tratados según nuestras "Políticas Permisivas Libres de bloqueador
                // CORS".
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                // .csrf(csrf -> csrf.disable()): Modificamos directriz desactivando CSRF
                // "Cross-Site Request Forgery".
                // ¿Qué teoría es esta?: Por la arquitectura del proyecto y su objetivo es API
                // pura de Microservicio HTTP con tokens JWT de Front a Back API en vez de usar
                // las "Sesiones y Cache por Web Cookies y JSP Forms viejos del MVC obsoleto", y
                // entonces esto evita que al recibir post desde React (Que va del mundo
                // exterior por HTTP Fetch) este bloquee injusta pero rígidamente e
                // incomprensiblemente tu Formulario con un error Código "Status 403 o 401 CSRF
                // Múltiple/Faltante" en Postman u en App y es totalmente de buena fe apagar su
                // exigente estado inyectable por sesión. (Stateless)
                .csrf(csrf -> csrf.disable())

                // Configurar el Control de Acceso Categórico general a Nivel de filtro Web
                // (Protege todo tu API de espías/Sin iniciar sesión y Cuáles sí son libres).
                .authorizeHttpRequests(auth -> auth
                        // requestMatchers(...) aplica la función para enmarcar a rutas absolutas bajo
                        // la wildcard "/**" (la ruta madre y todo lo que albergue de profundidad, sin
                        // exceptuar archivos hijos de ramas url en los request GET/PUT etc)
                        // .permitAll() Significa que no pasará por la revisión y rechazar el token de
                        // credencial para abrir puertas a los Anónimos.
                        // Y aquí la base clave solicitada para tí porque son puertas que deben estar
                        // expuestas por fuera.
                        .requestMatchers("/api/auth/**", "/api/form/**", "/api/form", "/api/users/**").permitAll()

                        // .anyRequest().authenticated() Significa: Cualquier cosa extra y distinta
                        // solicitada hoy o mañana que me inyecten en peticiones... Debe llevar un
                        // candado puesto y un login token previo. De otro tipo "Rebotarán a 403
                        // Forbidden Access Unauthorized".
                        .anyRequest().authenticated());

        // Arma toda la magia arriba documentada.
        return http.build();
    }

    /**
     * @Bean PasswordEncoder: Instancia de Componente Encripitador global único
     *       general.
     *       BCrypt: ¿Por qué este y no los otros o guardarla como 1234? Porque la
     *       teoría general de seguridad dictamina que contraseñas no se suben
     *       puras. Además, Bcrypt implementa mecanismos computacionales iterativos
     *       retardados que te permiten asegurar las claves. Bcrypt añade caracteres
     *       basura aleatorios variables que modifican un mismo hash inclusive
     *       ingresando misma contraseña en base de datos al momento. (Evitándonos
     *       así colisiones e identificaciones por bases diccionario maliciosas en
     *       bases filtradas mundiales llamadas Rainbow Tables o colisiones de MD5
     *       pasadas si roban el dump de postgreSQL).
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * @Bean CorsConfigurationSource: Esta es la pieza clave para la directiva CORS
     *       superior.
     *       Aquí programaremos la matriz genérica permisible de solicitudes
     *       cruzadas entre el DOM de Javascript exterior desde internet o
     *       localhost:4000 para no hacer saltar y romperte dolorosamente el
     *       Frontend en tu consola roja.
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // "*" Significa a absolutamente TODOS lados del internet, sea que venga desde
        // Facebook, Apple o de Localhost:3000 de React en Chrome u otro framework donde
        // no esté originado del propio 8080 del Back Java Spring. El backend permite el
        // flujo de entrada sin discriminar por el IP u host exterior HTTP externo de
        // ese dominio de React que va desde tu puerto de NodeJS o vite 3000 de IP
        // cliente del front origen web en javascript que nos hace GET Fetch del
        // formulario o de otros endpoints.
        configuration.setAllowedOrigins(List.of("*"));

        // Permite explícitamente y sin restricciones pasar a todos los recursos de la
        // red web Rest a enviar estas ordenes y HTTP verbos y mutaciones si se cumplen
        // con acceso (PUT POST y tambien OPTIONS es necesario para que Chrome detecte o
        // inspecciones y no haga de puente y mate tus solicitudes Pre-Flight previas
        // ocultas entre servidor browser por tu Front).
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        configuration.setAllowedHeaders(List.of("*"));

        // Registra, configura todas esas listas blancas preparadas con un filtro
        // wildcard root a nuestros recursos o paths directos bajo el context source y
        // raiz (todo en general y recursivo subnodo de /api/...) en el filtro cors para
        // Spring Tomcat del contexto superior (UrlBased de rutas con URL mapeados
        // arriba por las Regex o wildcard del Source de seguridad para cada llamado al
        // backend interno). Retornándolo como Bean general del Context.
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
