package com.universidad.organizacion.controller;

import com.universidad.organizacion.model.Estudiante;
import com.universidad.organizacion.model.Profesor;
import com.universidad.organizacion.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    @Autowired
    private PersonaService personaService;

    @PostMapping
    public ResponseEntity<Profesor> crearProfesor(
            @RequestParam String nombre,
            @RequestParam String correo,
            @RequestParam String especialidad) {
        return ResponseEntity.ok(personaService.crearProfesor(nombre, correo, especialidad));
    }

    @GetMapping
    public ResponseEntity<List<Profesor>> getProfesores() {
        return ResponseEntity.ok(personaService.getProfesores());
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam String usuario,
            @RequestParam String password) {
        boolean autenticado = personaService.login(usuario, password);
        if (autenticado) {
            return ResponseEntity.ok("Login exitoso");
        }
        return ResponseEntity.status(401).body("Credenciales inválidas");
    }

    @PostMapping("/evaluar")
    public ResponseEntity<String> evaluar(
            @RequestParam String codigoEstudiante,
            @RequestParam double nota) {
        Estudiante estudiante = personaService.getEstudiantePorCodigo(codigoEstudiante);
        if (estudiante == null) {
            return ResponseEntity.badRequest().body("Estudiante no encontrado");
        }
        personaService.evaluarEstudiante(estudiante, nota);
        return ResponseEntity.ok("Evaluación enviada");
    }
}
