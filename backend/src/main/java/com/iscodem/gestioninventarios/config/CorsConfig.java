package com.iscodem.gestioninventarios.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

/**
 * Configuración de CORS (Cross-Origin Resource Sharing) para la aplicación.
 * Permite que el frontend en Angular (localhost:4200) pueda comunicarse
 * con el backend sin errores de origen cruzado.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@Configuration
public class CorsConfig {

    /**
     * Bean que configura y registra el filtro CORS.
     *
     * @return Filtro CORS configurado
     */
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // Permitir el origen del frontend Angular
        config.addAllowedOrigin("http://localhost:4200");

        // Permitir métodos HTTP comunes
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // Permitir todos los encabezados
        config.addAllowedHeader("*");

        // Permitir credenciales
        config.setAllowCredentials(true);

        // Aplicar configuración a todas las rutas de la API
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", config);

        return new CorsFilter(source);
    }
}
