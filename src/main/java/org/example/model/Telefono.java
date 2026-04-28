package org.example.model;

public class Telefono {
    private int idTelefono;
    private int idCliente;
    private String numero;
    private String descripcion;

    public Telefono(){};

    public Telefono(int idTelefono, int idCliente, String numero, String descripcion){
        this.idTelefono = idTelefono;
        this.idCliente = idCliente;
        this.numero = numero;
        this.descripcion = descripcion;
    }

    public Telefono(int idCliente, String numero, String descripcion){
        this.idCliente = idCliente;
        this.numero = numero;
        this.descripcion = descripcion;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getIdTelefono() {
        return idTelefono;
    }

    @Override
    public String toString() {
        return "Telefono{" +
                "idCliente=" + idCliente +
                ", numero='" + numero + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
