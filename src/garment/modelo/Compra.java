/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.modelo;

import java.sql.Date;

public class Compra {
    private int idCompra;
    private Integer descuento;
    private Date fecha;
    private int idProveedor;
    
    public Compra() {
    }
    
    public Compra(int idCompra, Integer descuento, Date fecha, int idProveedor) {
        this.idCompra = idCompra;
        this.descuento = descuento;
        this.fecha = fecha;
        this.idProveedor = idProveedor;
    }
    
    public int getIdCompra() {
        return idCompra;
    }
    
    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }
    
    public Integer getDescuento() {
        return descuento;
    }
    
    public void setDescuento(Integer descuento) {
        this.descuento = descuento;
    }
    
    public Date getFecha() {
        return fecha;
    }
    
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    public int getIdProveedor() {
        return idProveedor;
    }
    
    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }
    
    @Override
    public String toString() {
        return "Compra #" + idCompra + " - " + fecha;
    }
}