/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.DetalleCompra;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleCompraDAO {
    
    public void insertar(DetalleCompra detalle) throws SQLException {
        String sql = "INSERT INTO tbl_detalle_compra (idCompra, idProducto, cantidad, monto) VALUES (?,?,?,?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, detalle.getIdCompra());
            pstmt.setInt(2, detalle.getIdProducto());
            pstmt.setInt(3, detalle.getCantidad());
            pstmt.setBigDecimal(4, detalle.getMonto());
            pstmt.executeUpdate();
        }
    }
    
    public List<DetalleCompra> listarPorCompra(int idCompra) throws SQLException {
        List<DetalleCompra> lista = new ArrayList<>();
        String sql = "SELECT idCompra, idProducto, cantidad, monto FROM tbl_detalle_compra WHERE idCompra = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCompra);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    DetalleCompra d = new DetalleCompra();
                    d.setIdCompra(rs.getInt("idCompra"));
                    d.setIdProducto(rs.getInt("idProducto"));
                    d.setCantidad(rs.getInt("cantidad"));
                    d.setMonto(rs.getBigDecimal("monto"));
                    lista.add(d);
                }
            }
        }
        return lista;
    }
}