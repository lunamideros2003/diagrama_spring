package com.universidad.organizacion.controller;

import com.universidad.organizacion.model.Estudiante;
import com.universidad.organizacion.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    @Autowired
    private PersonaService personaService;

    @PostMapping
    public ResponseEntity<Estudiante> crearEstudiante(
            @RequestParam String nombre,
            @RequestParam String correo,
            @RequestParam String codigo) {
        return ResponseEntity.ok(personaService.crearEstudiante(nombre, correo, codigo));
    }

    @GetMapping
    public ResponseEntity<List<Estudiante>> getEstudiantes() {
        return ResponseEntity.ok(personaService.getEstudiantes());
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

    @PostMapping("/notificar")
    public ResponseEntity<String> enviarNotificacion(
            @RequestParam String correo,
            @RequestParam String mensaje) {
        personaService.enviarNotificacion(correo, mensaje);
        return ResponseEntity.ok("Notificación enviada");
    }
}
