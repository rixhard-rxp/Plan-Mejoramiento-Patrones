package com.planmejoramiento.patrones.service;

import com.planmejoramiento.patrones.dto.UsuarioRegistroDTO;
import com.planmejoramiento.patrones.factory.SuscripcionFactory;
import com.planmejoramiento.patrones.model.Usuario;
import com.planmejoramiento.patrones.singleton.ConfiguracionPlataforma;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {
    
    private final List<Usuario> usuarioDb = new ArrayList<>();
    private Long idContador = 1L;

    public Usuario registrarUsuario(UsuarioRegistroDTO dto) {

        ConfiguracionPlataforma config = ConfiguracionPlataforma.getInstancia();
        System.out.println("Validando el registro en el servidor de la región: " + config.getRegionServidor());

        Usuario nuevoUsuario = SuscripcionFactory.crearUsuarioConPlan(
            idContador++, 
            dto.getNombre(), 
            dto.getEmail(), 
            dto.getTipoPlan()
        );

        usuarioDb.add(nuevoUsuario);
        return nuevoUsuario;
    }

    public List<Usuario> obtenerTodos() {
        return usuarioDb;
    }
}
