package org.example.model;

public class Cita {
    private int idCita;
    private String fecha;
    private String motivo;
    private int idMascota;
    private int idVeterinario;

    public Cita(){};

    public Cita(int idCita, String fecha, String motivo, int idMascota, int idVeterinario){
        this.idCita = idCita;
        this.fecha = fecha;
        this.motivo = motivo;
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
    }

    public Cita(String fecha, String motivo, int idMascota, int idVeterinario){
        this.fecha = fecha;
        this.motivo = motivo;
        this.idMascota = idMascota;
        this.idVeterinario = idVeterinario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public int getIdVeterinario() {
        return idVeterinario;
    }

    public void setIdVeterinario(int idVeterinario) {
        this.idVeterinario = idVeterinario;
    }

    public int getIdCita() {
        return idCita;
    }

    @Override
    public String toString() {
        return "Cita{" +
                "fecha='" + fecha + '\'' +
                ", motivo='" + motivo + '\'' +
                ", idMascota=" + idMascota +
                ", idVeterinario=" + idVeterinario +
                '}';
    }
}
