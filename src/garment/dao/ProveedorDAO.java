/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Proveedor;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO {
    
    public void insertar(Proveedor proveedor) throws SQLException {
        String sql = "INSERT INTO tbl_proveedor (nombreEmpresa, correo, telefono) VALUES (?,?,?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, proveedor.getNombreEmpresa());
            pstmt.setString(2, proveedor.getCorreo());
            pstmt.setString(3, proveedor.getTelefono());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) proveedor.setIdProveedor(rs.getInt(1));
            }
        }
    }
    
    public List<Proveedor> listar() throws SQLException {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT idProveedor, nombreEmpresa, correo, telefono FROM tbl_proveedor";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Proveedor p = new Proveedor();
                p.setIdProveedor(rs.getInt("idProveedor"));
                p.setNombreEmpresa(rs.getString("nombreEmpresa"));
                p.setCorreo(rs.getString("correo"));
                p.setTelefono(rs.getString("telefono"));
                lista.add(p);
            }
        }
        return lista;
    }
    
    public Proveedor obtenerPorId(int id) throws SQLException {
        String sql = "SELECT idProveedor, nombreEmpresa, correo, telefono FROM tbl_proveedor WHERE idProveedor = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Proveedor p = new Proveedor();
                    p.setIdProveedor(rs.getInt("idProveedor"));
                    p.setNombreEmpresa(rs.getString("nombreEmpresa"));
                    p.setCorreo(rs.getString("correo"));
                    p.setTelefono(rs.getString("telefono"));
                    return p;
                }
            }
        }
        return null;
    }
    
    public void actualizar(Proveedor proveedor) throws SQLException {
        String sql = "UPDATE tbl_proveedor SET nombreEmpresa=?, correo=?, telefono=? WHERE idProveedor=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, proveedor.getNombreEmpresa());
            pstmt.setString(2, proveedor.getCorreo());
            pstmt.setString(3, proveedor.getTelefono());
            pstmt.setInt(4, proveedor.getIdProveedor());
            pstmt.executeUpdate();
        }
    }
    
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM tbl_proveedor WHERE idProveedor = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}