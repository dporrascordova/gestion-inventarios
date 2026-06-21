package com.iscodem.gestioninventarios.repository;

import com.iscodem.gestioninventarios.model.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Producto.
 * Proporciona operaciones CRUD básicas y consultas derivadas de Spring Data JPA.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
