/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Categoria;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {
    public List<Categoria> listar() throws SQLException {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT idCategoria, nombreCategoria FROM tbl_categoria ORDER BY nombreCategoria";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Categoria c = new Categoria();
                c.setIdCategoria(rs.getInt("idCategoria"));
                c.setNombreCategoria(rs.getString("nombreCategoria"));
                lista.add(c);
            }
        }
        return lista;
    }
    
    public Categoria obtenerPorId(int id) throws SQLException {
        String sql = "SELECT idCategoria, nombreCategoria FROM tbl_categoria WHERE idCategoria = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Categoria c = new Categoria();
                    c.setIdCategoria(rs.getInt("idCategoria"));
                    c.setNombreCategoria(rs.getString("nombreCategoria"));
                    return c;
                }
            }
        }
        return null;
    }
    
    public void insertar(Categoria categoria) throws SQLException {
        String sql = "INSERT INTO tbl_categoria (nombreCategoria) VALUES (?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, categoria.getNombreCategoria());
            pstmt.executeUpdate();
        }
    }
    
    public void actualizar(Categoria categoria) throws SQLException {
        String sql = "UPDATE tbl_categoria SET nombreCategoria = ? WHERE idCategoria = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, categoria.getNombreCategoria());
            pstmt.setInt(2, categoria.getIdCategoria());
            pstmt.executeUpdate();
        }
    }
    
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM tbl_categoria WHERE idCategoria = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}