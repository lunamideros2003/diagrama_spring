package com.universidad.organizacion.model;

import com.universidad.organizacion.interfaces.Notificable;
import com.universidad.organizacion.interfaces.Autenticable;

public class Estudiante extends Persona implements Notificable, Autenticable {
    private String codigo;

    public Estudiante() {}

    public Estudiante(String nombre, String correo, String codigo) {
        super(nombre, correo);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public void enviarNotificaciones(String mensaje) {
        System.out.println("Estudiante recibiendo notificación: " + mensaje);
    }

    @Override
    public boolean login(String usuario, String password) {
        return this.getCorreo().equals(usuario) && this.getCodigo().equals(password);
    }
}
