package com.example.tarea2.controller;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
public class UsuariosController {

    List<String> peliculas = new ArrayList<>();

    public UsuariosController() {
        for (int i = 1; i <= 5; i++) {
            peliculas.add("Película " + i);
        }
    }

    @GetMapping("/futuro")
    public String futuro() {
        return "En 5 años seré una ingeniera de sistemas exitosa.";
    }

    @GetMapping("/peliculas")
    public List<String> verPeliculas() {
        return peliculas;
    }

    @PostMapping("/peliculas")
    public String agregarPelicula(@RequestParam String nombre) {
        peliculas.add(nombre);
        return "Película agregada: " + nombre;
    }
}