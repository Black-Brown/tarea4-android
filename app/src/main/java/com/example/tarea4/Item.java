package com.example.tarea4;

public class Item {
    private String nombre;
    private int imagenId;

    public Item(String nombre, int imagenId) {
        this.nombre = nombre;
        this.imagenId = imagenId;
    }

    public String getNombre() {
        return nombre;
    }

    public int getImagenId() {
        return imagenId;
    }
}
