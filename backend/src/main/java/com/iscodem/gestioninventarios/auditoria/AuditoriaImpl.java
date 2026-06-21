package com.iscodem.gestioninventarios.auditoria;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

/**
 * Implementación de AuditorAware que provee el usuario actual para auditoría.
 * Retorna un valor estático "SYSTEM_USER" por simplicidad.
 *
 * @author Iscodem
 * @version 1.0.0
 */
public class AuditoriaImpl implements AuditorAware<String> {

    /**
     * Retorna el nombre del usuario que realiza las operaciones de auditoría.
     *
     * @return Optional conteniendo "SYSTEM_USER"
     */
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("SYSTEM_USER");
    }
}
