package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Cita;
import org.example.model.Telefono;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TelefonoDAO {

    public void insertarTelefono(Telefono telefono){
        String sql = "INSERT INTO telefono(id_cliente, numero, descripcion) VALUES (?, ?, ?)";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, telefono.getIdCliente());
            ps.setString(2, telefono.getNumero());
            ps.setString(3, telefono.getDescripcion());

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println(telefono.getNumero() + " del cliente " + telefono.getIdCliente() + " añadido a la base de datos.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Telefono> consultarTelefonos() {
        List<Telefono> telefonos = new ArrayList<>();
        String sql = "SELECT * FROM telefono";

        try{
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {
                Telefono telefono = new Telefono(
                        rs.getInt("id_telefono"),
                        rs.getInt("id_cliente"),
                        rs.getString("numero"),
                        rs.getString("descripcion")
                );

                telefonos.add(telefono);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return telefonos;
    }

    public void actualizarNumero(int idTelefono, String numero) {
        String sql = "UPDATE telefono SET numero = ? WHERE id_telefono = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, numero);
            ps.setInt(2, idTelefono);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Número de teléfono " + idTelefono + " actualizado a '" + numero + "'.");
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public void actualizarDescripcion(int idTelefono, String descripcion) {
        String sql = "UPDATE telefono SET descripcion = ? WHERE id_telefono = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, descripcion);
            ps.setInt(2, idTelefono);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Descripción de teléfono " + idTelefono + " actualizada a '" + descripcion + "'.");
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public void eliminarTelefono (int idTelefono){
        String sql = "DELETE FROM telefono WHERE id_telefono = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idTelefono);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Teléfono con id " + idTelefono + " eliminado de la base de datos.");
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public List<Telefono> mostrarTelefonosPorDniCliente(String dni){
        List<Telefono> telefonos = new ArrayList<>();
        String sql = "SELECT t.id_telefono, t.id_cliente, t.numero, t.descripcion " +
            "FROM telefono t " +
            "JOIN cliente c ON t.id_cliente = c.id_cliente " +
            "WHERE c.dni_cliente = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, dni);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Telefono telefono = new Telefono(
                        rs.getInt("id_telefono"),
                        rs.getInt("id_cliente"),
                        rs.getString("numero"),
                        rs.getString("descripcion")
                );

                telefonos.add(telefono);
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return telefonos;
    }
}
