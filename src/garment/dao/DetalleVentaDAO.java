/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.DetalleVenta;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleVentaDAO {
    
    public List<DetalleVenta> listarPorVenta(int idVenta) throws SQLException {
        List<DetalleVenta> lista = new ArrayList<>();
        String sql = "SELECT idProducto, idVenta, cantidad, monto FROM tbl_detalle_venta WHERE idVenta = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idVenta);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    DetalleVenta d = new DetalleVenta();
                    d.setIdProducto(rs.getInt("idProducto"));
                    d.setIdVenta(rs.getInt("idVenta"));
                    d.setCantidad(rs.getInt("cantidad"));
                    d.setMonto(rs.getBigDecimal("monto"));
                    lista.add(d);
                }
            }
        }
        return lista;
    }
}