package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Veterinario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeterinarioDAO {

    public void insertarVeterinario(Veterinario veterinario){
        String sql = "INSERT INTO veterinario(nombre, numero_colegiado) VALUES (?, ?)";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, veterinario.getNombre());
            ps.setString(2, veterinario.getNumeroColegiado());

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println(veterinario.getNombre() + " con número de colegiado " + veterinario.getNumeroColegiado() + " añadido/a a la base de datos.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Veterinario> consultarVeterinarios() {
        List<Veterinario> veterinarios = new ArrayList<>();
        String sql = "SELECT * FROM veterinario";

        try{
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Veterinario veterinario = new Veterinario(
                        rs.getInt("id_veterinario"),
                        rs.getString("nombre"),
                        rs.getString("numero_colegiado")
                );

                veterinarios.add(veterinario);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return veterinarios;
    }

    public void actualizarNombreVeterinario (int idVeterinario, String nombre){
        String sql = "UPDATE veterinario SET nombre = ? WHERE id_veterinario = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setInt(2, idVeterinario);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Nombre de veterinario/a " + idVeterinario + " actualizado a '" + nombre + "'.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void actualizarNumeroColegiadoVeterinario (int idVeterinario, String numeroColegiado){
        String sql = "UPDATE veterinario SET numero_colegiado = ? WHERE id_veterinario = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, numeroColegiado);
            ps.setInt(2, idVeterinario);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Número de colegiado de veterinario/a " + idVeterinario + " actualizado a '" + numeroColegiado + "'.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void eliminarVeterinario (int idVeterinario) {
        String sql = "DELETE FROM veterinario WHERE id_veterinario = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idVeterinario);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Veterinario/a con id " + idVeterinario + " eliminado/a de la base de datos.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean existeNumeroColegiado(String numeroColegiado){
        String sql = "SELECT COUNT(*) FROM veterinario WHERE numero_colegiado = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, numeroColegiado);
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

    public Veterinario buscarVeterinarioPorId(int idVeterinario) {
        String sql = "SELECT id_veterinario, nombre, numero_colegiado FROM veterinario WHERE id_veterinario = ?";

        Veterinario veterinario = null;

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idVeterinario);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                veterinario = new Veterinario(
                        rs.getInt("id_veterinario"),
                        rs.getString("nombre"),
                        rs.getString("numero_colegiado")
                );
            }

            rs.close();
            ps.close();
            conn.close();

            return veterinario;
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Veterinario buscarVeterinarioPorNumeroColegiado(String numeroColegiado) {
        String sql = "SELECT id_veterinario, nombre, numero_colegiado FROM veterinario WHERE numero_colegiado = ?";

        Veterinario veterinario = null;

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, numeroColegiado);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                veterinario = new Veterinario(
                        rs.getInt("id_veterinario"),
                        rs.getString("nombre"),
                        rs.getString("numero_colegiado")
                );
            }

            rs.close();
            ps.close();
            conn.close();

            return veterinario;
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> rankingVeterinarios(){
        List<String> consultas = new ArrayList<>();
        String sql = "SELECT v.nombre, v.numero_colegiado, COUNT(c.id_cita) AS total_visitas " +
                "FROM veterinario v " +
                "INNER JOIN cita c ON v.id_veterinario = c.id_veterinario " +
                "GROUP BY v.id_veterinario, v.nombre, v.numero_colegiado " +
                "ORDER BY total_visitas DESC " +
                "LIMIT 10";

        try{
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                String consulta = rs.getString("nombre") + " - Número de colegiado: "
                        + rs.getString("numero_colegiado") + " - Visitas realizadas: "
                        + rs.getInt("total_visitas") + ".";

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
