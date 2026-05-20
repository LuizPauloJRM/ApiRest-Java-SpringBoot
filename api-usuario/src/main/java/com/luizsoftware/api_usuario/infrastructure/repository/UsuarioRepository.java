package com.luizsoftware.api_usuario.infrastructure.repository;

import com.luizsoftware.api_usuario.infrastructure.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario,String> {
}
