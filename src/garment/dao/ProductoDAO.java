/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Producto;
import garment.db.ConexionBD;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {
    
    public void insertar(Producto producto) throws SQLException {
        String sql = "INSERT INTO tbl_producto (nombre, stock, precio, idColor, idTalla, idMarca, idCategoria) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, producto.getNombre());
            pstmt.setInt(2, producto.getStock());
            pstmt.setBigDecimal(3, producto.getPrecio());
            pstmt.setInt(4, producto.getIdColor());
            pstmt.setInt(5, producto.getIdTalla());
            pstmt.setInt(6, producto.getIdMarca());
            pstmt.setInt(7, producto.getIdCategoria());
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    producto.setIdProducto(rs.getInt(1));
                }
            }
        }
    }
    
    public List<Producto> listar() throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT idProducto, nombre, stock, precio, idColor, idTalla, idMarca, idCategoria FROM tbl_producto ORDER BY idProducto";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setIdProducto(rs.getInt("idProducto"));
                p.setNombre(rs.getString("nombre"));
                p.setStock(rs.getInt("stock"));
                p.setPrecio(rs.getBigDecimal("precio"));
                p.setIdColor(rs.getInt("idColor"));
                p.setIdTalla(rs.getInt("idTalla"));
                p.setIdMarca(rs.getInt("idMarca"));
                p.setIdCategoria(rs.getInt("idCategoria"));
                lista.add(p);
            }
        }
        return lista;
    }
    
    public Producto obtenerPorId(int id) throws SQLException {
        String sql = "SELECT idProducto, nombre, stock, precio, idColor, idTalla, idMarca, idCategoria FROM tbl_producto WHERE idProducto = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Producto p = new Producto();
                    p.setIdProducto(rs.getInt("idProducto"));
                    p.setNombre(rs.getString("nombre"));
                    p.setStock(rs.getInt("stock"));
                    p.setPrecio(rs.getBigDecimal("precio"));
                    p.setIdColor(rs.getInt("idColor"));
                    p.setIdTalla(rs.getInt("idTalla"));
                    p.setIdMarca(rs.getInt("idMarca"));
                    p.setIdCategoria(rs.getInt("idCategoria"));
                    return p;
                }
            }
        }
        return null;
    }
    
    public void actualizar(Producto producto) throws SQLException {
        String sql = "UPDATE tbl_producto SET nombre=?, stock=?, precio=?, idColor=?, idTalla=?, idMarca=?, idCategoria=? WHERE idProducto=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, producto.getNombre());
            pstmt.setInt(2, producto.getStock());
            pstmt.setBigDecimal(3, producto.getPrecio());
            pstmt.setInt(4, producto.getIdColor());
            pstmt.setInt(5, producto.getIdTalla());
            pstmt.setInt(6, producto.getIdMarca());
            pstmt.setInt(7, producto.getIdCategoria());
            pstmt.setInt(8, producto.getIdProducto());
            pstmt.executeUpdate();
        }
    }
    
    public void eliminar(int idProducto) throws SQLException {
        String sql = "DELETE FROM tbl_producto WHERE idProducto = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idProducto);
            pstmt.executeUpdate();
        }
    }
    
    // Método especial para actualizar stock (usado en ventas)
    public void actualizarStock(int idProducto, int nuevoStock) throws SQLException {
        String sql = "UPDATE tbl_producto SET stock = ? WHERE idProducto = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, nuevoStock);
            pstmt.setInt(2, idProducto);
            pstmt.executeUpdate();
        }
    }
}
