package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Cita;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    public void insertarCita(Cita cita){
        String sql = "INSERT INTO cita(fecha, motivo, id_mascota, id_veterinario) VALUES (?, ?, ?, ?)";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            java.sql.Date fechaSql = java.sql.Date.valueOf(cita.getFecha());

            ps.setDate(1, fechaSql);
            ps.setString(2, cita.getMotivo());
            ps.setInt(3, cita.getIdMascota());
            ps.setInt(4, cita.getIdVeterinario());

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Cita creada: Mascota: " + cita.getIdMascota() + " - Veterinario: " + cita.getIdVeterinario() + " - Fecha: " + cita.getFecha() + " - Motivo: " + cita.getMotivo() + ".");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Cita> consultarCitas() {
        List<Cita> citas = new ArrayList<>();
        String sql = "SELECT * FROM cita ORDER BY fecha ASC";

        try{
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Cita cita = new Cita(
                        rs.getInt("id_cita"),
                        rs.getString("fecha"),
                        rs.getString("motivo"),
                        rs.getInt("id_mascota"),
                        rs.getInt("id_veterinario")
                );

                citas.add(cita);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return citas;
    }

    public void actualizarFechaCita(int idCita, String fecha){
        String sql = "UPDATE cita SET fecha = ? WHERE id_cita = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            java.sql.Date fechaSql = java.sql.Date.valueOf(fecha);

            ps.setDate(1, fechaSql);
            ps.setInt(2, idCita);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Fecha de cita " + idCita + " actualizada a '" + fecha + "'.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void actualizarMotivoCita(int idCita, String motivo){
        String sql = "UPDATE cita SET motivo = ? WHERE id_cita = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, motivo);
            ps.setInt(2, idCita);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Motivo de cita " + idCita + " actualizado a '" + motivo + "'.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void actualizarVeterinarioCita(int idCita, int idVeterinario){
        String sql = "UPDATE cita SET id_veterinario = ? WHERE id_cita = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idVeterinario);
            ps.setInt(2, idCita);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Doctor de cita " + idCita + " actualizado a doctor con id '" + idVeterinario + "'.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void eliminarCita(int idCita){
        String sql = "DELETE FROM cita WHERE id_cita = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idCita);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Cita con id " + idCita + " eliminada de la base de datos.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Cita> mostrarCitasPorDniCliente(String dni){
        List<Cita> citas = new ArrayList<>();
        String sql = "SELECT c.id_cita, c.fecha, c.motivo, c.id_mascota, c.id_veterinario " +
            "FROM cita c " +
            "JOIN mascota m ON c.id_mascota = m.id_mascota " +
            "JOIN cliente cl ON m.id_cliente = cl.id_cliente " +
            "WHERE cl.dni_cliente = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, dni);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cita cita = new Cita(
                        rs.getInt("id_cita"),
                        rs.getString("fecha"),
                        rs.getString("motivo"),
                        rs.getInt("id_mascota"),
                        rs.getInt("id_veterinario")
                );

                citas.add(cita);
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return citas;
    }

    public List<Cita> mostrarCitasPorNumeroColegiado(String numeroColegiado){
        List<Cita> citas = new ArrayList<>();
        String sql = "SELECT c.id_cita, c.fecha, c.motivo, c.id_mascota, c.id_veterinario " +
            "FROM cita c " +
            "JOIN veterinario v ON c.id_veterinario = v.id_veterinario " +
            "WHERE v.numero_colegiado = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, numeroColegiado);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cita cita = new Cita(
                        rs.getInt("id_cita"),
                        rs.getString("fecha"),
                        rs.getString("motivo"),
                        rs.getInt("id_mascota"),
                        rs.getInt("id_veterinario")
                );

                citas.add(cita);
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return citas;
    }

    public List<Cita> mostrarCitasPorFecha(String fecha){
        List<Cita> citas = new ArrayList<>();
        String sql = "SELECT id_cita, fecha, motivo, id_mascota, id_veterinario FROM cita WHERE fecha = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            java.sql.Date fechaSql = java.sql.Date.valueOf(fecha);

            ps.setDate(1, fechaSql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cita cita = new Cita(
                        rs.getInt("id_cita"),
                        rs.getString("fecha"),
                        rs.getString("motivo"),
                        rs.getInt("id_mascota"),
                        rs.getInt("id_veterinario")
                );

                citas.add(cita);
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return citas;
    }

    public List<Cita> mostrarCitasPorIdMascota(int idMascota){
        List<Cita> citas = new ArrayList<>();
        String sql = "SELECT id_cita, fecha, motivo, id_mascota, id_veterinario FROM cita WHERE id_mascota = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idMascota);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cita cita = new Cita(
                        rs.getInt("id_cita"),
                        rs.getString("fecha"),
                        rs.getString("motivo"),
                        rs.getInt("id_mascota"),
                        rs.getInt("id_veterinario")
                );

                citas.add(cita);
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return citas;
    }
}
