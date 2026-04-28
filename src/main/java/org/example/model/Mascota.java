package org.example.model;

public class Mascota {
    private int idMascota;
    private int idCliente;
    private String nombre;
    private String especie;
    private String numeroChip;

    public Mascota(){};

    public Mascota(int idMascota, int idCliente, String nombre, String especie, String numeroChip){
        this.idMascota = idMascota;
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.especie = especie;
        this.numeroChip = numeroChip;
    }

    public Mascota(int idCliente, String nombre, String especie, String numeroChip){
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.especie = especie;
        this.numeroChip = numeroChip;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getNumeroChip() {
        return numeroChip;
    }

    public void setNumeroChip(String numeroChip) {
        this.numeroChip = numeroChip;
    }

    public int getIdMascota() {
        return idMascota;
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "idCliente=" + idCliente +
                ", nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", numeroChip='" + numeroChip + '\'' +
                '}';
    }
}
