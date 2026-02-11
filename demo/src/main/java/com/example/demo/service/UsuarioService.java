package com.example.demo.service;

import com.ejemplo.demo.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    public List<Usuario> obtenerUsuarios() {
        return List.of(
                new Usuario(1L, "Ana"),
                new Usuario(2L, "Carlos"),
                new Usuario(3L, "Lucía")
        );
    }
}
