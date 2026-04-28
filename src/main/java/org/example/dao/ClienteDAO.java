package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void insertarCliente(Cliente cliente){
        String sql = "INSERT INTO cliente(nombre, dni_cliente) VALUES (?, ?)";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getDniCliente());

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println(cliente.getNombre() + " con DNI: " + cliente.getDniCliente() + " añadido a la base de datos.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Cliente> consultarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente ORDER BY nombre ASC";

        try{
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()){
                Cliente cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("dni_cliente")
                );

                clientes.add(cliente);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return clientes;
    }

    public void actualizarNombreCliente (int idCliente, String nombre){
        String sql = "UPDATE cliente SET nombre = ? WHERE id_cliente = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setInt(2, idCliente);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Nombre de cliente " + idCliente + " actualizado a '" + nombre + "'.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void actualizarDniCliente (int idCliente, String dniCliente){
        String sql = "UPDATE cliente SET dni_cliente = ? WHERE id_cliente = ?";

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, dniCliente);
            ps.setInt(2, idCliente);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Dni de cliente " + idCliente + " actualizado a '" + dniCliente + "'.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void eliminarCliente (int idCliente) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";
        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idCliente);

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Cliente con id " + idCliente + " eliminado de la base de datos.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean existeDni(String dniCliente){
        String sql = "SELECT COUNT(*) FROM cliente WHERE dni_cliente = ?";
        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, dniCliente);
            ResultSet rs = ps.executeQuery();

            if (rs.next()){
                if (rs.getInt(1) > 0) {
                    rs.close();
                    ps.close();
                    conn.close();
                    return true;
                }
            }

            ps.close();
            rs.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public Cliente buscarClientePorDni(String dni){
        String sql = "SELECT id_cliente, nombre, dni_cliente FROM cliente WHERE dni_cliente = ?";

        Cliente cliente = null;

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, dni);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("dni_cliente")
                );
            }

            rs.close();
            ps.close();
            conn.close();

            return cliente;
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Cliente buscarClientePorId(int idCliente){
        String sql = "SELECT id_cliente, nombre, dni_cliente FROM cliente WHERE id_cliente = ?";

        Cliente cliente = null;

        try{
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idCliente);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("dni_cliente")
                );
            }

            rs.close();
            ps.close();
            conn.close();

            return cliente;
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> rankingClientes(){
        List<String> consultas = new ArrayList<>();
        String sql = "SELECT c.nombre, c.dni_cliente, COUNT(ci.id_cita) AS total " +
                "FROM cliente c " +
                "INNER JOIN mascota m ON c.id_cliente = m.id_cliente " +
                "INNER JOIN cita ci ON m.id_mascota = ci.id_mascota " +
                "GROUP BY c.id_cliente, c.nombre, c.dni_cliente " +
                "ORDER BY total DESC " +
                "LIMIT 10";

        try{
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                String consulta = rs.getString("nombre") + " - DNI: "
                        + rs.getString("dni_cliente")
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