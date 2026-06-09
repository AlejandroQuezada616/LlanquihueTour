package model;

public class Persona {

    private String nombre;
    private Rut rut;
    private Direccion direccion;

    public Persona(String nombre, Rut rut, Direccion direccion) {
        this.nombre = nombre;
        this.rut = rut;
        this.direccion = direccion;
    }

    public String toString() {
        return nombre + " | " + rut + " | " + direccion;
    }
}