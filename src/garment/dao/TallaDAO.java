/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Talla;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TallaDAO {
    public List<Talla> listar() throws SQLException {
        List<Talla> lista = new ArrayList<>();
        String sql = "SELECT idTalla, nombreTalla FROM tbl_talla ORDER BY nombreTalla";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Talla t = new Talla();
                t.setIdTalla(rs.getInt("idTalla"));
                t.setNombreTalla(rs.getString("nombreTalla"));
                lista.add(t);
            }
        }
        return lista;
    }
    
    public Talla obtenerPorId(int id) throws SQLException {
        String sql = "SELECT idTalla, nombreTalla FROM tbl_talla WHERE idTalla = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Talla t = new Talla();
                    t.setIdTalla(rs.getInt("idTalla"));
                    t.setNombreTalla(rs.getString("nombreTalla"));
                    return t;
                }
            }
        }
        return null;
    }
    
    public void insertar(Talla talla) throws SQLException {
        String sql = "INSERT INTO tbl_talla (nombreTalla) VALUES (?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, talla.getNombreTalla());
            pstmt.executeUpdate();
        }
    }
    
    public void actualizar(Talla talla) throws SQLException {
        String sql = "UPDATE tbl_talla SET nombreTalla = ? WHERE idTalla = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, talla.getNombreTalla());
            pstmt.setInt(2, talla.getIdTalla());
            pstmt.executeUpdate();
        }
    }
    
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM tbl_talla WHERE idTalla = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}