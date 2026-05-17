package com.example.demousuario.controller;

import com.example.demousuario.repository.UsuarioDAO;
import com.example.demousuario.model.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioDAO usuarioDAO;

    public UsuarioController(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioDAO.listarUsuarios();
    }

    @PostMapping
    public void insertarUsuario(@RequestBody Usuario usuario) {
        usuarioDAO.insertarUsuario(usuario);
    }
}