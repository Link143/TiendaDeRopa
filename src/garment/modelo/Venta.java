/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.modelo;

import java.math.BigDecimal;
import java.sql.Date;

public class Venta {
    private int idVenta;
    private BigDecimal total;
    private Date fecha;
    private int idEmpleado;
    private int idCliente;
    
    public Venta() {
    }
    
    public Venta(BigDecimal total, Date fecha, int idEmpleado, int idCliente) {
        this.total = total;
        this.fecha = fecha;
        this.idEmpleado = idEmpleado;
        this.idCliente = idCliente;
    }
    
    public Venta(int idVenta, BigDecimal total, Date fecha, int idEmpleado, int idCliente) {
        this.idVenta = idVenta;
        this.total = total;
        this.fecha = fecha;
        this.idEmpleado = idEmpleado;
        this.idCliente = idCliente;
    }
    
    public int getIdVenta() {
        return idVenta;
    }
    
    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }
    
    public BigDecimal getTotal() {
        return total;
    }
    
    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    
    public Date getFecha() {
        return fecha;
    }
    
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    public int getIdEmpleado() {
        return idEmpleado;
    }
    
    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }
    
    public int getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    @Override
    public String toString() {
        return "Venta #" + idVenta + " - $" + total + " - " + fecha;
    }
}