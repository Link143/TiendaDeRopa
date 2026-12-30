/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Persona;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {
    
    public void insertar(Persona persona) throws SQLException {
        String sql = "INSERT INTO tbl_persona (nombres, apellidoPaterno, apellidoMaterno, telefono, correo, idEmpleado, idCliente) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, persona.getNombres());
            pstmt.setString(2, persona.getApellidoPaterno());
            pstmt.setString(3, persona.getApellidoMaterno());
            pstmt.setString(4, persona.getTelefono());
            pstmt.setString(5, persona.getCorreo());
            pstmt.setObject(6, persona.getIdEmpleado(), Types.INTEGER);
            pstmt.setObject(7, persona.getIdCliente(), Types.INTEGER);
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) persona.setIdPersona(rs.getInt(1));
            }
        }
    }
    
    public void actualizar(Persona persona) throws SQLException {
        String sql = "UPDATE tbl_persona SET nombres=?, apellidoPaterno=?, apellidoMaterno=?, telefono=?, correo=?, idEmpleado=?, idCliente=? WHERE idPersona=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, persona.getNombres());
            pstmt.setString(2, persona.getApellidoPaterno());
            pstmt.setString(3, persona.getApellidoMaterno());
            pstmt.setString(4, persona.getTelefono());
            pstmt.setString(5, persona.getCorreo());
            pstmt.setObject(6, persona.getIdEmpleado(), Types.INTEGER);
            pstmt.setObject(7, persona.getIdCliente(), Types.INTEGER);
            pstmt.setInt(8, persona.getIdPersona());
            pstmt.executeUpdate();
        }
    }
    
    public void eliminar(int idPersona) throws SQLException {
        String sql = "DELETE FROM tbl_persona WHERE idPersona = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idPersona);
            pstmt.executeUpdate();
        }
    }
    
    public Persona obtenerPorId(int id) throws SQLException {
        String sql = "SELECT idPersona, nombres, apellidoPaterno, apellidoMaterno, telefono, correo, idEmpleado, idCliente FROM tbl_persona WHERE idPersona = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Persona p = new Persona();
                    p.setIdPersona(rs.getInt("idPersona"));
                    p.setNombres(rs.getString("nombres"));
                    p.setApellidoPaterno(rs.getString("apellidoPaterno"));
                    p.setApellidoMaterno(rs.getString("apellidoMaterno"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setCorreo(rs.getString("correo"));
                    p.setIdEmpleado((Integer) rs.getObject("idEmpleado"));
                    p.setIdCliente((Integer) rs.getObject("idCliente"));
                    return p;
                }
            }
        }
        return null;
    }
    
    public Persona obtenerPorIdCliente(int idCliente) throws SQLException {
        String sql = "SELECT idPersona, nombres, apellidoPaterno, apellidoMaterno, telefono, correo, idEmpleado, idCliente FROM tbl_persona WHERE idCliente = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCliente);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Persona p = new Persona();
                    p.setIdPersona(rs.getInt("idPersona"));
                    p.setNombres(rs.getString("nombres"));
                    p.setApellidoPaterno(rs.getString("apellidoPaterno"));
                    p.setApellidoMaterno(rs.getString("apellidoMaterno"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setCorreo(rs.getString("correo"));
                    p.setIdEmpleado((Integer) rs.getObject("idEmpleado"));
                    p.setIdCliente((Integer) rs.getObject("idCliente"));
                    return p;
                }
            }
        }
        return null;
    }
    
    public List<Persona> listar() throws SQLException {
        List<Persona> lista = new ArrayList<>();
        String sql = "SELECT * FROM tbl_persona";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Persona p = new Persona();
                p.setIdPersona(rs.getInt("idPersona"));
                p.setNombres(rs.getString("nombres"));
                p.setApellidoPaterno(rs.getString("apellidoPaterno"));
                p.setApellidoMaterno(rs.getString("apellidoMaterno"));
                p.setTelefono(rs.getString("telefono"));
                p.setCorreo(rs.getString("correo"));
                p.setIdEmpleado((Integer) rs.getObject("idEmpleado"));
                p.setIdCliente((Integer) rs.getObject("idCliente"));
                lista.add(p);
            }
        }
        return lista;
    }
    
    public Persona obtenerPorIdEmpleado(int idEmpleado) throws SQLException {
    String sql = "SELECT idPersona, nombres, apellidoPaterno, apellidoMaterno, telefono, correo, idEmpleado, idCliente FROM tbl_persona WHERE idEmpleado = ?";
    try (Connection conn = ConexionBD.obtenerConexion();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, idEmpleado);
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                Persona p = new Persona();
                p.setIdPersona(rs.getInt("idPersona"));
                p.setNombres(rs.getString("nombres"));
                p.setApellidoPaterno(rs.getString("apellidoPaterno"));
                p.setApellidoMaterno(rs.getString("apellidoMaterno"));
                p.setTelefono(rs.getString("telefono"));
                p.setCorreo(rs.getString("correo"));
                p.setIdEmpleado(rs.getInt("idEmpleado"));
                p.setIdCliente((Integer) rs.getObject("idCliente"));
                return p;
            }
        }
    }
    return null;
}
    
    
    
    
    
}