package com.luizsoftware.api_usuario.controller;

import com.luizsoftware.api_usuario.bo.UsuarioBO;
import com.luizsoftware.api_usuario.infrastructure.entities.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//Receber os dados
@RestController
@RequestMapping("/usuarios") // Aponta a uri da chamada /usuarios/
public class UsuarioController {

    private final UsuarioBO usuarioBO;

    public UsuarioController (UsuarioBO usuarioBO){
        this.usuarioBO = usuarioBO;
    }

    @PostMapping
    public ResponseEntity<Usuario>salvaUsuario(@RequestBody Usuario usuario){
        return ResponseEntity.ok().body(usuarioBO.salvaUsuario(usuario));
    }
}
