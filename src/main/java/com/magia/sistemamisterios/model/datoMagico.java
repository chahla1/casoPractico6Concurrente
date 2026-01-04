package com.magia.sistemamisterios.model;

public class datoMagico {

    private String nombre;
    private int poder;

    public datoMagico(String nombre, int poder) {
        this.nombre = nombre;
        this.poder = poder;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPoder() {
        return poder;
    }

    public void setPoder(int poder) {
        this.poder = poder;
    }
}
