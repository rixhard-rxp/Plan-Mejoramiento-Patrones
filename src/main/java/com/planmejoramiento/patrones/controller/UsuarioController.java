package com.planmejoramiento.patrones.controller;

import com.planmejoramiento.patrones.dto.UsuarioRegistroDTO;
import com.planmejoramiento.patrones.model.Usuario;
import com.planmejoramiento.patrones.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public Usuario crearUsuario(@RequestBody UsuarioRegistroDTO dto) {
        return usuarioService.registrarUsuario(dto);
    }

    @GetMapping
    public List<Usuario> listrUsuarios() {
        return usuarioService.obtenerTodos();
    }
    
}
