package com.universidad.organizacion.controller;

import com.universidad.organizacion.model.*;
import com.universidad.organizacion.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    @PostMapping
    public ResponseEntity<?> crearPersona(@RequestBody Map<String, String> datos) {
        String nombre = datos.get("nombre");
        String correo = datos.get("correo");
        String tipo = datos.get("tipo");
        String parametro = datos.get("parametro");
        String password = datos.get("password");

        switch (tipo) {
            case "ADMINISTRATIVO":
                return ResponseEntity.ok(personaService.crearAdministrativo(nombre, correo, parametro));
            case "ESTUDIANTE":
                return ResponseEntity.ok(personaService.crearEstudiante(nombre, correo, parametro));
            case "PROFESOR":
                return ResponseEntity.ok(personaService.crearProfesor(nombre, correo, parametro));
            default:
                return ResponseEntity.badRequest().body("Tipo de persona inválido");
        }
    }

    @GetMapping
    public ResponseEntity<?> getPersonas(@RequestParam(required = false) String tipo) {
        if (tipo == null) {
            return ResponseEntity.ok(personaService.getTodasPersonas());
        }
        switch (tipo) {
            case "ADMINISTRATIVO":
                return ResponseEntity.ok(personaService.getAdministrativos());
            case "ESTUDIANTE":
                return ResponseEntity.ok(personaService.getEstudiantes());
            case "PROFESOR":
                return ResponseEntity.ok(personaService.getProfesores());
            default:
                return ResponseEntity.badRequest().body("Tipo de persona inválido");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> datos) {
        String usuario = datos.get("usuario");
        String password = datos.get("password");
        boolean autenticado = personaService.login(usuario, password);
        if (autenticado) {
            return ResponseEntity.ok("Login exitoso");
        }
        return ResponseEntity.status(401).body("Credenciales inválidas");
    }

    @PostMapping("/notificar")
    public ResponseEntity<String> enviarNotificacion(@RequestBody Map<String, String> datos) {
        String correo = datos.get("correo");
        String mensaje = datos.get("mensaje");
        personaService.enviarNotificacion(correo, mensaje);
        return ResponseEntity.ok("Notificación enviada");
    }

    @PostMapping("/aprobar")
    public ResponseEntity<String> aprobarSolicitud(@RequestBody Map<String, String> datos) {
        String codigoSolicitud = datos.get("codigoSolicitud");
        personaService.aprobarSolicitud(codigoSolicitud);
        return ResponseEntity.ok("Solicitud aprobada");
    }

    @PostMapping("/evaluar")
    public ResponseEntity<String> evaluar(@RequestBody Map<String, String> datos) {
        String codigoEstudiante = datos.get("codigoEstudiante");
        double nota = Double.parseDouble(datos.get("nota"));
        Estudiante estudiante = personaService.getEstudiantePorCodigo(codigoEstudiante);
        if (estudiante == null) {
            return ResponseEntity.badRequest().body("Estudiante no encontrado");
        }
        personaService.evaluarEstudiante(estudiante, nota);
        return ResponseEntity.ok("Evaluación enviada");
    }
}
