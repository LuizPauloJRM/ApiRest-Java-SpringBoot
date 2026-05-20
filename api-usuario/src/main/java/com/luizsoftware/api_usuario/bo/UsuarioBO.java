package com.luizsoftware.api_usuario.bo;

import com.luizsoftware.api_usuario.infrastructure.entities.Usuario;
import com.luizsoftware.api_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioBO {
    private final UsuarioRepository usuarioRepository;

    public UsuarioBO(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    //Salvar usuário
    //Dados de salvar chega atraves da controller
    public Usuario salvaUsuario(Usuario usuario){
        return usuarioRepository.save(usuario);
    }
}
