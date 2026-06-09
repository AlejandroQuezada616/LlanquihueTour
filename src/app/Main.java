package app;

import model.*;

public class Main {
    public static void main(String[] args) {

        Direccion d1 = new Direccion("Av. Lago 123", "Llanquihue", "Los Lagos");
        Rut r1 = new Rut("12345678-9");
        Cliente c1 = new Cliente("Juan Pérez", r1, d1);

        Direccion d2 = new Direccion("Calle Sur 456", "Puerto Varas", "Los Lagos");
        Rut r2 = new Rut("98765432-1");
        Cliente c2 = new Cliente("María González", r2, d2);

        System.out.println(c1);
        System.out.println(c2);
    }
}