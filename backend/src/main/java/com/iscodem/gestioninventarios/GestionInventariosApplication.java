package com.iscodem.gestioninventarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Punto de entrada principal de la aplicación de Gestión de Inventarios.
 * Esta aplicación permite el CRUD completo de productos.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@SpringBootApplication
@EnableJpaAuditing
public class GestionInventariosApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionInventariosApplication.class, args);
    }
}
