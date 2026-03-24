package com.example.demo.model;

// =====================================================
// MODEL — Persona.java
// Ana: el Model define la estructura del dato.
// Solo tiene los campos que nos pidieron:
// id, nombre y correo.
// =====================================================
public class Persona {

    private int id;
    private String nombre;
    private String correo;

    // Constructor: Karla lo usa para crear personas fácilmente
    public Persona(int id, String nombre, String correo) {
        this.id     = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    // Getters: Spring Boot los necesita para convertir a JSON
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    // Setters: buena práctica en Java
    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
