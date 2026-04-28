package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Mascota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    public void insertarMascota(Mascota mascota){
        String sql = "INSERT INTO mascota(id_cliente, nombre, especie, numero_chip) VALUES (?, ?, ?, ?)";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);


            ps.setInt(1, mascota.getIdCliente());
            ps.setString(2, mascota.getNombre());
            ps.setString(3, mascota.getEspecie());
            ps.setString(4, mascota.getNumeroChip());

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println(mascota.getEspecie() + " " + mascota.getNombre() + " añadido/a a la base de datos.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Mascota> consultarMascotas() {
        List<Mascota> mascotas = new ArrayList<>();
        String sql = "SELECT * FROM mascota ORDER BY especie ASC";

        try{
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Mascota mascota = new Mascota(
                        rs.getInt("id_mascota"),
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("especie"),
                        rs.getString("numero_chip")
                );

                mascotas.add(mascota);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return mascotas;
    }

    public void actualizarNombreMascota (int idMascota, String nombre){
        String sql = "UPDATE mascota SET nombre = ? WHERE id_mascota = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setInt(2, idMascota);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Nombre de mascota " + idMascota + " actualizado a '" + nombre + "'.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void actualizarEspecieMascota (int idMascota, String especie) {
        String sql = "UPDATE mascota SET especie = ? WHERE id_mascota = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, especie);
            ps.setInt(2,idMascota);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Especie de mascota " + idMascota + " actualizado a '" + especie + "'.");
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public void actualizarNumeroChipMascota(int idMascota, String numeroChip) {
        String sql = "UPDATE mascota SET numero_chip = ? WHERE id_mascota = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, numeroChip);
            ps.setInt(2, idMascota);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Número de chip de mascota " + idMascota + " actualizado a '" + numeroChip + "'.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void eliminarMascota (int idMascota) {
        String sql = "DELETE FROM mascota WHERE id_mascota = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idMascota);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Mascota con id " + idMascota + " eliminado de la base de datos.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean existeNumeroChip(String numeroChip){
        String sql = "SELECT COUNT(*) FROM mascota WHERE numero_chip = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, numeroChip);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                if (rs.getInt(1)>0){
                    rs.close();
                    ps.close();
                    conn.close();
                    return true;
                }
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public List<Mascota> mostrarMascotasPorCliente(int idCliente){
        List<Mascota> mascotas = new ArrayList<>();
        String sql = "SELECT id_mascota, id_cliente, nombre, especie, numero_chip FROM mascota WHERE id_cliente = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idCliente);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Mascota mascota = new Mascota(
                        rs.getInt("id_mascota"),
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("especie"),
                        rs.getString("numero_chip")
                );

                mascotas.add(mascota);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return mascotas;
    }

    public Mascota buscarMascotaPorId(int idMascota) {
        String sql = "SELECT id_mascota, id_cliente, nombre, especie, numero_chip FROM mascota WHERE id_mascota = ?";

        Mascota mascota = null;

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idMascota);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                mascota = new Mascota(
                        rs.getInt("id_mascota"),
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("especie"),
                        rs.getString("numero_chip")
                );
            }

            rs.close();
            ps.close();
            conn.close();

            return mascota;
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> rankingMascotas(){
        List<String> consultas = new ArrayList<>();
        String sql = "SELECT m.nombre AS mascota, c.nombre AS dueno, c.dni_cliente, COUNT(ci.id_cita) AS total " +
                "FROM mascota m " +
                "INNER JOIN cliente c ON m.id_cliente = c.id_cliente " +
                "INNER JOIN cita ci ON m.id_mascota = ci.id_mascota " +
                "GROUP BY m.id_mascota, m.nombre, c.nombre, c.dni_cliente " +
                "ORDER BY total DESC " +
                "LIMIT 10";

        try{
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                String consulta = rs.getString("mascota") + " - Dueño: "
                        + rs.getString("dueno") + " - DNI: "
                        + rs.getString("dni_cliente") + " - Visitas realizadas: " + rs.getInt("total") + ".";

                consultas.add(consulta);
            }
            rs.close();
            stmt.close();
            conn.close();

            return consultas;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> rankingMascotasPorEspecie(){
        List<String> consultas = new ArrayList<>();
        String sql = "SELECT m.especie, COUNT(ci.id_cita) AS total " +
                "FROM mascota m " +
                "INNER JOIN cita ci ON m.id_mascota = ci.id_mascota " +
                "GROUP BY m.especie " +
                "ORDER BY total DESC";

        try{
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                String consulta = rs.getString("especie")
                        + " - Visitas realizadas: " + rs.getInt("total") + ".";

                consultas.add(consulta);
            }
            rs.close();
            stmt.close();
            conn.close();

            return consultas;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
