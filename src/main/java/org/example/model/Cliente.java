package org.example.model;

public class Cliente {
    private int idCliente;
    private String nombre;
    private String dniCliente;

    public Cliente(){};

    public Cliente(int idCliente, String nombre, String dniCliente){
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.dniCliente = dniCliente;
    }

    public Cliente(String nombre, String dniCliente){
        this.nombre = nombre;
        this.dniCliente = dniCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDniCliente() {
        return dniCliente;
    }

    public void setDniCliente(String dniCliente) {
        this.dniCliente = dniCliente;
    }

    public int getIdCliente() {
        return idCliente;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", dniCliente='" + dniCliente + '\'' +
                '}';
    }
}
