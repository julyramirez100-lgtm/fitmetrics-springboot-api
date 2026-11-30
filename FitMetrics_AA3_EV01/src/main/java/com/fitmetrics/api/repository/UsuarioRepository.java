package com.fitmetrics.api.repository;

import com.fitmetrics.api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio Spring Data JPA para consultas y persistencia de la entidad {@link Usuario}.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    /**
     * Busca un usuario por su correo electrónico único.
     *
     * @param email correo electrónico normalizado
     * @return usuario encontrado, o vacío si no existe
     */
    Optional<Usuario> findByEmail(String email);

    /**
     * Verifica si ya existe un usuario registrado con el correo indicado.
     *
     * @param email correo electrónico normalizado
     * @return {@code true} si el correo ya está registrado
     */
    boolean existsByEmail(String email);
}
