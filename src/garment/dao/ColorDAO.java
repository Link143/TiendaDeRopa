/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Color;
import garment.db.ConexionBD; // Asegúrate de que la ruta sea correcta
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ColorDAO {
    
    // Obtener todos los colores
    public List<Color> listar() throws SQLException {
        List<Color> lista = new ArrayList<>();
        String sql = "SELECT idColor, nombreColor FROM tbl_color ORDER BY nombreColor";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Color c = new Color();
                c.setIdColor(rs.getInt("idColor"));
                c.setNombreColor(rs.getString("nombreColor"));
                lista.add(c);
            }
        }
        return lista;
    }
    
    // Obtener color por ID
    public Color obtenerPorId(int id) throws SQLException {
        String sql = "SELECT idColor, nombreColor FROM tbl_color WHERE idColor = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Color c = new Color();
                    c.setIdColor(rs.getInt("idColor"));
                    c.setNombreColor(rs.getString("nombreColor"));
                    return c;
                }
            }
        }
        return null;
    }
    
    // Insertar un color
    public void insertar(Color color) throws SQLException {
        String sql = "INSERT INTO tbl_color (nombreColor) VALUES (?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, color.getNombreColor());
            pstmt.executeUpdate();
            // Opcional: recuperar el ID generado
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    color.setIdColor(rs.getInt(1));
                }
            }
        }
    }
    
    // Actualizar un color
    public void actualizar(Color color) throws SQLException {
        String sql = "UPDATE tbl_color SET nombreColor = ? WHERE idColor = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, color.getNombreColor());
            pstmt.setInt(2, color.getIdColor());
            pstmt.executeUpdate();
        }
    }
    
    // Eliminar un color por ID
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM tbl_color WHERE idColor = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}