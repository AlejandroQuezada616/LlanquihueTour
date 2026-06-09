package model;

public class Cliente extends Persona {

    public Cliente(String nombre, Rut rut, Direccion direccion) {
        super(nombre, rut, direccion);
    }

    public String toString() {
        return "Cliente -> " + super.toString();
    }
}