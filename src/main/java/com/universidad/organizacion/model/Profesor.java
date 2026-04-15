package com.universidad.organizacion.model;

import com.universidad.organizacion.interfaces.Autenticable;
import com.universidad.organizacion.interfaces.Evaluable;

public class Profesor extends Persona implements Autenticable, Evaluable {
    private String especialidad;

    public Profesor() {}

    public Profesor(String nombre, String correo, String especialidad) {
        super(nombre, correo);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public boolean login(String usuario, String password) {
        return this.getCorreo().equals(usuario) && this.getEspecialidad().equals(password);
    }

    @Override
    public void evaluar(Estudiante estudiante, double nota) {
        System.out.println("Profesor evaluando a " + estudiante.getNombre() + " con nota: " + nota);
    }
}
