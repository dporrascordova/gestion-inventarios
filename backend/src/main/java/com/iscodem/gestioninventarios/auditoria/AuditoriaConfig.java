package com.iscodem.gestioninventarios.auditoria;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Optional;

/**
 * Configuración de auditoría para el sistema.
 * Habilita el seguimiento automático de quién crea y modifica los registros.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@Configuration
@EnableJpaAuditing
public class AuditoriaConfig {

    /**
     * Bean que proporciona el usuario actual para auditoría.
     * Por simplicidad, retorna un usuario estático "SYSTEM_USER".
     * En producción, esto se integraría con el sistema de autenticación.
     *
     * @return Implementación de AuditorAware que provee el usuario de auditoría
     */
    @Bean
    public AuditorAware<String> auditorProvider() {
        return new AuditoriaImpl();
    }
}
