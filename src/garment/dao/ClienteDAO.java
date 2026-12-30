/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Cliente;
import garment.modelo.Persona;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    
    private PersonaDAO personaDAO = new PersonaDAO();
    
    // Insertar cliente junto con su persona
    public void insertar(Cliente cliente) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionBD.obtenerConexion();
            conn.setAutoCommit(false);
            
            Persona persona = cliente.getPersona();
            persona.setIdCliente(null);
            personaDAO.insertar(persona);
            int idPersona = persona.getIdPersona();
            
            String sqlCliente = "INSERT INTO tbl_cliente (cuenta) VALUES (?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlCliente, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setString(1, cliente.getCuenta());
                pstmt.executeUpdate();
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) cliente.setIdCliente(rs.getInt(1));
                }
            }
            
            String sqlUpdatePersona = "UPDATE tbl_persona SET idCliente = ? WHERE idPersona = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdatePersona)) {
                pstmt.setInt(1, cliente.getIdCliente());
                pstmt.setInt(2, idPersona);
                pstmt.executeUpdate();
            }
            
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.setAutoCommit(true);
        }
    }
    
    // Actualizar cliente y su persona asociada
    public void actualizar(Cliente cliente) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionBD.obtenerConexion();
            conn.setAutoCommit(false);
            
            // Actualizar cliente
            String sqlCliente = "UPDATE tbl_cliente SET cuenta = ? WHERE idCliente = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlCliente)) {
                pstmt.setString(1, cliente.getCuenta());
                pstmt.setInt(2, cliente.getIdCliente());
                pstmt.executeUpdate();
            }
            
            // Actualizar persona asociada
            Persona persona = cliente.getPersona();
            persona.setIdCliente(cliente.getIdCliente());
            personaDAO.actualizar(persona);
            
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.setAutoCommit(true);
        }
    }
    
    // Eliminar cliente y su persona asociada
    public void eliminar(int idCliente) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionBD.obtenerConexion();
            conn.setAutoCommit(false);
            
            // Primero obtener la persona para eliminar
            Persona persona = personaDAO.obtenerPorIdCliente(idCliente);
            if (persona != null) {
                personaDAO.eliminar(persona.getIdPersona());
            }
            
            // Luego eliminar cliente
            String sqlCliente = "DELETE FROM tbl_cliente WHERE idCliente = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlCliente)) {
                pstmt.setInt(1, idCliente);
                pstmt.executeUpdate();
            }
            
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.setAutoCommit(true);
        }
    }
    
    // Listar clientes con sus datos de persona
    public List<Cliente> listar() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT c.idCliente, c.cuenta, p.idPersona, p.nombres, p.apellidoPaterno, p.apellidoMaterno, p.telefono, p.correo " +
                     "FROM tbl_cliente c INNER JOIN tbl_persona p ON c.idCliente = p.idCliente";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Persona persona = new Persona();
                persona.setIdPersona(rs.getInt("idPersona"));
                persona.setNombres(rs.getString("nombres"));
                persona.setApellidoPaterno(rs.getString("apellidoPaterno"));
                persona.setApellidoMaterno(rs.getString("apellidoMaterno"));
                persona.setTelefono(rs.getString("telefono"));
                persona.setCorreo(rs.getString("correo"));
                persona.setIdCliente(rs.getInt("idCliente"));
                
                Cliente cliente = new Cliente();
                cliente.setIdCliente(rs.getInt("idCliente"));
                cliente.setCuenta(rs.getString("cuenta"));
                cliente.setPersona(persona);
                lista.add(cliente);
            }
        }
        return lista;
    }
    
    // Obtener cliente por ID (con persona)
    public Cliente obtenerPorId(int idCliente) throws SQLException {
        String sql = "SELECT c.idCliente, c.cuenta, p.idPersona, p.nombres, p.apellidoPaterno, p.apellidoMaterno, p.telefono, p.correo " +
                     "FROM tbl_cliente c INNER JOIN tbl_persona p ON c.idCliente = p.idCliente WHERE c.idCliente = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCliente);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Persona persona = new Persona();
                    persona.setIdPersona(rs.getInt("idPersona"));
                    persona.setNombres(rs.getString("nombres"));
                    persona.setApellidoPaterno(rs.getString("apellidoPaterno"));
                    persona.setApellidoMaterno(rs.getString("apellidoMaterno"));
                    persona.setTelefono(rs.getString("telefono"));
                    persona.setCorreo(rs.getString("correo"));
                    persona.setIdCliente(rs.getInt("idCliente"));
                    
                    Cliente cliente = new Cliente();
                    cliente.setIdCliente(rs.getInt("idCliente"));
                    cliente.setCuenta(rs.getString("cuenta"));
                    cliente.setPersona(persona);
                    return cliente;
                }
            }
        }
        return null;
    }
}