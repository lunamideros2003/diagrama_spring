package com.universidad.organizacion.model;

import com.universidad.organizacion.interfaces.Aprobador;
import com.universidad.organizacion.interfaces.Notificable;

public class Administrativo extends Persona implements Aprobador, Notificable {
    private String area;

    public Administrativo() {}

    public Administrativo(String nombre, String correo, String area) {
        super(nombre, correo);
        this.area = area;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    @Override
    public void comprobarSolicitud(String codigoSolicitud) {
        System.out.println("Administrativo verificando solicitud: " + codigoSolicitud);
    }

    @Override
    public void enviarNotificaciones(String mensaje) {
        System.out.println("Enviando notificación: " + mensaje);
    }
}
