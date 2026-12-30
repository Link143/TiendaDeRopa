/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Venta;
import garment.modelo.DetalleVenta;
import garment.modelo.Producto;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.List;

public class VentaDAO {
    
    private ProductoDAO productoDAO = new ProductoDAO();
    
    public void registrarVenta(Venta venta, List<DetalleVenta> detalles) throws SQLException {
    Connection conn = null;
    try {
        conn = ConexionBD.obtenerConexion();
        conn.setAutoCommit(false);
        
        // 1. Insertar venta
        String sqlVenta = "INSERT INTO tbl_venta (total, fecha, idEmpleado, idCliente) VALUES (?,?,?,?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setBigDecimal(1, venta.getTotal());
            pstmt.setDate(2, venta.getFecha());
            pstmt.setInt(3, venta.getIdEmpleado());
            pstmt.setInt(4, venta.getIdCliente());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) venta.setIdVenta(rs.getInt(1));
            }
        }
        
        // 2. Insertar detalles y actualizar stock usando la misma conexión
        String sqlDetalle = "INSERT INTO tbl_detalle_venta (idProducto, idVenta, cantidad, monto) VALUES (?,?,?,?)";
        String sqlGetStock = "SELECT stock FROM tbl_producto WHERE idProducto = ? FOR UPDATE"; // bloqueo para evitar concurrencia
        String sqlUpdateStock = "UPDATE tbl_producto SET stock = stock - ? WHERE idProducto = ?";
        
        for (DetalleVenta detalle : detalles) {
            // Obtener stock actual (con bloqueo)
            int stockActual;
            try (PreparedStatement pstmtStock = conn.prepareStatement(sqlGetStock)) {
                pstmtStock.setInt(1, detalle.getIdProducto());
                try (ResultSet rs = pstmtStock.executeQuery()) {
                    if (rs.next()) stockActual = rs.getInt("stock");
                    else throw new SQLException("Producto no encontrado: " + detalle.getIdProducto());
                }
            }
            int nuevoStock = stockActual - detalle.getCantidad();
            if (nuevoStock < 0) throw new SQLException("Stock insuficiente para producto ID " + detalle.getIdProducto());
            
            // Actualizar stock
            try (PreparedStatement pstmtUpdate = conn.prepareStatement(sqlUpdateStock)) {
                pstmtUpdate.setInt(1, detalle.getCantidad());
                pstmtUpdate.setInt(2, detalle.getIdProducto());
                pstmtUpdate.executeUpdate();
            }
            
            // Insertar detalle
            try (PreparedStatement pstmt = conn.prepareStatement(sqlDetalle)) {
                pstmt.setInt(1, detalle.getIdProducto());
                pstmt.setInt(2, venta.getIdVenta());
                pstmt.setInt(3, detalle.getCantidad());
                pstmt.setBigDecimal(4, detalle.getMonto());
                pstmt.executeUpdate();
            }
        }
        
        conn.commit();
    } catch (SQLException e) {
        if (conn != null) conn.rollback();
        throw e;
    } finally {
        if (conn != null) {
            conn.setAutoCommit(true); // restaurar
            conn.close();
        }
    }
}
    
    public List<Venta> listar() throws SQLException {
        List<Venta> lista = new java.util.ArrayList<>();
        String sql = "SELECT idVenta, total, fecha, idEmpleado, idCliente FROM tbl_venta";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Venta v = new Venta();
                v.setIdVenta(rs.getInt("idVenta"));
                v.setTotal(rs.getBigDecimal("total"));
                v.setFecha(rs.getDate("fecha"));
                v.setIdEmpleado(rs.getInt("idEmpleado"));
                v.setIdCliente(rs.getInt("idCliente"));
                lista.add(v);
            }
        }
        return lista;
    }
    
    public Venta obtenerPorId(int id) throws SQLException {
        String sql = "SELECT idVenta, total, fecha, idEmpleado, idCliente FROM tbl_venta WHERE idVenta = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Venta v = new Venta();
                    v.setIdVenta(rs.getInt("idVenta"));
                    v.setTotal(rs.getBigDecimal("total"));
                    v.setFecha(rs.getDate("fecha"));
                    v.setIdEmpleado(rs.getInt("idEmpleado"));
                    v.setIdCliente(rs.getInt("idCliente"));
                    return v;
                }
            }
        }
        return null;
    }
}