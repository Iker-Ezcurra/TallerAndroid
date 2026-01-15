package com.example.taller;

public class Coche {
    private String matricula;
    private String marca;
    private String modelo;
    private int km;
    private String numeroBastidor;

    public Coche(String matricula, String marca, String modelo, int km, String numeroBastidor) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.km = km;
        this.numeroBastidor = numeroBastidor;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getKm() {
        return km;
    }

    public String getNumeroBastidor() {
        return numeroBastidor;
    }

    @Override
    public String toString() {
        return "Matrícula: " + matricula +
                "\nMarca: " + marca +
                "\nModelo: " + modelo +
                "\nKM: " + km +
                "\nBastidor: " + numeroBastidor +
                "\n-------------------\n";
    }
}
