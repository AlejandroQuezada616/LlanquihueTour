package model;

public class Rut {
    private String numero;

    public Rut(String numero) {
        if (numero == null || !numero.matches("[0-9]+-[0-9kK]")) {
            throw new IllegalArgumentException("RUT inválido");
        }
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }

    public String toString() {
        return numero;
    }
}