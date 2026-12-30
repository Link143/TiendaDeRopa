/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Marca;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarcaDAO {
    public List<Marca> listar() throws SQLException {
        List<Marca> lista = new ArrayList<>();
        String sql = "SELECT idMarca, nombreMarca FROM tbl_marca ORDER BY nombreMarca";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Marca m = new Marca();
                m.setIdMarca(rs.getInt("idMarca"));
                m.setNombreMarca(rs.getString("nombreMarca"));
                lista.add(m);
            }
        }
        return lista;
    }
    
    public Marca obtenerPorId(int id) throws SQLException {
        String sql = "SELECT idMarca, nombreMarca FROM tbl_marca WHERE idMarca = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Marca m = new Marca();
                    m.setIdMarca(rs.getInt("idMarca"));
                    m.setNombreMarca(rs.getString("nombreMarca"));
                    return m;
                }
            }
        }
        return null;
    }
    
    public void insertar(Marca marca) throws SQLException {
        String sql = "INSERT INTO tbl_marca (nombreMarca) VALUES (?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, marca.getNombreMarca());
            pstmt.executeUpdate();
        }
    }
    
    public void actualizar(Marca marca) throws SQLException {
        String sql = "UPDATE tbl_marca SET nombreMarca = ? WHERE idMarca = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, marca.getNombreMarca());
            pstmt.setInt(2, marca.getIdMarca());
            pstmt.executeUpdate();
        }
    }
    
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM tbl_marca WHERE idMarca = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}