package com.universidad.organizacion.controller;

import com.universidad.organizacion.model.*;
import com.universidad.organizacion.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administrativos")
public class AdministrativoController {

    @Autowired
    private PersonaService personaService;

    @PostMapping
    public ResponseEntity<Administrativo> crearAdministrativo(
            @RequestParam String nombre,
            @RequestParam String correo,
            @RequestParam String area) {
        return ResponseEntity.ok(personaService.crearAdministrativo(nombre, correo, area));
    }

    @GetMapping
    public ResponseEntity<List<Administrativo>> getAdministrativos() {
        return ResponseEntity.ok(personaService.getAdministrativos());
    }

    @PostMapping("/aprobar")
    public ResponseEntity<String> aprobarSolicitud(@RequestParam String codigoSolicitud) {
        personaService.aprobarSolicitud(codigoSolicitud);
        return ResponseEntity.ok("Solicitud aprobada");
    }

    @PostMapping("/notificar")
    public ResponseEntity<String> enviarNotificacion(
            @RequestParam String correo,
            @RequestParam String mensaje) {
        personaService.enviarNotificacion(correo, mensaje);
        return ResponseEntity.ok("Notificación enviada");
    }
}
