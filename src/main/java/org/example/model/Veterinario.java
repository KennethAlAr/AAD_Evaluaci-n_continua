package org.example.model;

public class Veterinario {
    private int idVeterinario;
    private String nombre;
    private String numeroColegiado;

    public Veterinario(){};

    public Veterinario(int idVeterinario, String nombre, String numeroColegiado){
        this.idVeterinario = idVeterinario;
        this.nombre = nombre;
        this.numeroColegiado = numeroColegiado;
    }

    public Veterinario(String nombre, String numeroColegiado){
        this.nombre = nombre;
        this.numeroColegiado = numeroColegiado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumeroColegiado() {
        return numeroColegiado;
    }

    public void setNumeroColegiado(String numeroColegiado) {
        this.numeroColegiado = numeroColegiado;
    }

    public int getIdVeterinario() {
        return idVeterinario;
    }

    @Override
    public String toString() {
        return "Veterinario{" +
                "nombre='" + nombre + '\'' +
                ", numeroColegiado='" + numeroColegiado + '\'' +
                '}';
    }
}
