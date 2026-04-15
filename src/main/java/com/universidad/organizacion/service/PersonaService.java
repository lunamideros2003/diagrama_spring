package com.universidad.organizacion.service;

import com.universidad.organizacion.interfaces.*;
import com.universidad.organizacion.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PersonaService {

    private final List<Administrativo> administrativos = new ArrayList<>();
    private final List<Estudiante> estudiantes = new ArrayList<>();
    private final List<Profesor> profesores = new ArrayList<>();
    private final Map<String, String> usuarios = new HashMap<>();

    @Autowired
    private CorreoService correoService;

    public Administrativo crearAdministrativo(String nombre, String correo, String area) {
        Administrativo admin = new Administrativo(nombre, correo, area);
        administrativos.add(admin);
        usuarios.put(correo, area + "_" + nombre);
        return admin;
    }

    public Estudiante crearEstudiante(String nombre, String correo, String codigo) {
        Estudiante est = new Estudiante(nombre, correo, codigo);
        estudiantes.add(est);
        usuarios.put(correo, codigo);
        return est;
    }

    public Profesor crearProfesor(String nombre, String correo, String especialidad) {
        Profesor prof = new Profesor(nombre, correo, especialidad);
        profesores.add(prof);
        usuarios.put(correo, especialidad + "_" + nombre);
        return prof;
    }

    public Map<String, List<?>> getTodasPersonas() {
        Map<String, List<?>> personas = new HashMap<>();
        personas.put("administrativos", administrativos);
        personas.put("estudiantes", estudiantes);
        personas.put("profesores", profesores);
        return personas;
    }

    public List<Administrativo> getAdministrativos() {
        return administrativos;
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public List<Profesor> getProfesores() {
        return profesores;
    }

    public Estudiante getEstudiantePorCodigo(String codigo) {
        return estudiantes.stream()
                .filter(e -> e.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
    }

    public boolean login(String usuario, String password) {
        String storedPassword = usuarios.get(usuario);
        return storedPassword != null && storedPassword.equals(password);
    }

    public void enviarNotificacion(String correo, String mensaje) {
        correoService.enviarCorreo(correo, "Notificación Universidad", mensaje);
    }

    public void aprobarSolicitud(String codigoSolicitud) {
        System.out.println("Solicitud " + codigoSolicitud + " aprobada");
    }

    public void evaluarEstudiante(Estudiante estudiante, double nota) {
        String mensaje = "Estimado " + estudiante.getNombre() + 
                        ", su nota final es: " + nota;
        correoService.enviarCorreo(estudiante.getCorreo(), "Resultado de Evaluación", mensaje);
    }
}
