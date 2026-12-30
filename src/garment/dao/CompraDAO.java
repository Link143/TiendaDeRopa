/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Compra;
import garment.modelo.DetalleCompra;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {
    
    // Insertar solo la cabecera de la compra (sin detalles)
    public void insertar(Compra compra) throws SQLException {
        String sql = "INSERT INTO tbl_compra (descuento, fecha, idProveedor) VALUES (?,?,?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setObject(1, compra.getDescuento(), Types.INTEGER);
            pstmt.setDate(2, compra.getFecha());
            pstmt.setInt(3, compra.getIdProveedor());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) compra.setIdCompra(rs.getInt(1));
            }
        }
    }
    
    // Registrar una compra completa (con detalles y actualización de stock)
    public void registrarCompra(Compra compra, List<DetalleCompra> detalles) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionBD.obtenerConexion();
            conn.setAutoCommit(false);
            
            // 1. Insertar cabecera de compra
            String sqlCompra = "INSERT INTO tbl_compra (descuento, fecha, idProveedor) VALUES (?,?,?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlCompra, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setObject(1, compra.getDescuento(), Types.INTEGER);
                pstmt.setDate(2, compra.getFecha());
                pstmt.setInt(3, compra.getIdProveedor());
                pstmt.executeUpdate();
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) compra.setIdCompra(rs.getInt(1));
                }
            }
            
            // 2. Insertar detalles y actualizar stock (sumar cantidad)
            String sqlDetalle = "INSERT INTO tbl_detalle_compra (idCompra, idProducto, cantidad, monto) VALUES (?,?,?,?)";
            String sqlUpdateStock = "UPDATE tbl_producto SET stock = stock + ? WHERE idProducto = ?";
            
            for (DetalleCompra detalle : detalles) {
                detalle.setIdCompra(compra.getIdCompra());
                try (PreparedStatement pstmt = conn.prepareStatement(sqlDetalle)) {
                    pstmt.setInt(1, detalle.getIdCompra());
                    pstmt.setInt(2, detalle.getIdProducto());
                    pstmt.setInt(3, detalle.getCantidad());
                    pstmt.setBigDecimal(4, detalle.getMonto());
                    pstmt.executeUpdate();
                }
                // Actualizar stock (sumar cantidad comprada)
                try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdateStock)) {
                    pstmt.setInt(1, detalle.getCantidad());
                    pstmt.setInt(2, detalle.getIdProducto());
                    pstmt.executeUpdate();
                }
            }
            
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.close();
        }
    }
    
    public List<Compra> listar() throws SQLException {
        List<Compra> lista = new ArrayList<>();
        String sql = "SELECT idCompra, descuento, fecha, idProveedor FROM tbl_compra";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Compra c = new Compra();
                c.setIdCompra(rs.getInt("idCompra"));
                c.setDescuento((Integer) rs.getObject("descuento"));
                c.setFecha(rs.getDate("fecha"));
                c.setIdProveedor(rs.getInt("idProveedor"));
                lista.add(c);
            }
        }
        return lista;
    }
    
    public Compra obtenerPorId(int id) throws SQLException {
        String sql = "SELECT idCompra, descuento, fecha, idProveedor FROM tbl_compra WHERE idCompra = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Compra c = new Compra();
                    c.setIdCompra(rs.getInt("idCompra"));
                    c.setDescuento((Integer) rs.getObject("descuento"));
                    c.setFecha(rs.getDate("fecha"));
                    c.setIdProveedor(rs.getInt("idProveedor"));
                    return c;
                }
            }
        }
        return null;
    }
    
    // Actualizar cabecera de compra (no es común, pero por completitud)
    public void actualizar(Compra compra) throws SQLException {
        String sql = "UPDATE tbl_compra SET descuento=?, fecha=?, idProveedor=? WHERE idCompra=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setObject(1, compra.getDescuento(), Types.INTEGER);
            pstmt.setDate(2, compra.getFecha());
            pstmt.setInt(3, compra.getIdProveedor());
            pstmt.setInt(4, compra.getIdCompra());
            pstmt.executeUpdate();
        }
    }
    
    public void eliminar(int idCompra) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionBD.obtenerConexion();
            conn.setAutoCommit(false);
            // Primero eliminar los detalles asociados
            String sqlDetalle = "DELETE FROM tbl_detalle_compra WHERE idCompra = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlDetalle)) {
                pstmt.setInt(1, idCompra);
                pstmt.executeUpdate();
            }
            // Luego eliminar la compra
            String sqlCompra = "DELETE FROM tbl_compra WHERE idCompra = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlCompra)) {
                pstmt.setInt(1, idCompra);
                pstmt.executeUpdate();
            }
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.close();
        }
    }
}