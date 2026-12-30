/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.modelo;

import java.math.BigDecimal;

public class Producto {
    private int idProducto;
    private String nombre;
    private int stock;
    private BigDecimal precio;
    private int idColor;
    private int idTalla;
    private int idMarca;
    private int idCategoria;
    
    public Producto() {
    }
    
    public Producto(String nombre, int stock, BigDecimal precio, int idColor, int idTalla, int idMarca, int idCategoria) {
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
        this.idColor = idColor;
        this.idTalla = idTalla;
        this.idMarca = idMarca;
        this.idCategoria = idCategoria;
    }
    
    public Producto(int idProducto, String nombre, int stock, BigDecimal precio, int idColor, int idTalla, int idMarca, int idCategoria) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
        this.idColor = idColor;
        this.idTalla = idTalla;
        this.idMarca = idMarca;
        this.idCategoria = idCategoria;
    }
    
    public int getIdProducto() {
        return idProducto;
    }
    
    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public int getStock() {
        return stock;
    }
    
    public void setStock(int stock) {
        this.stock = stock;
    }
    
    public BigDecimal getPrecio() {
        return precio;
    }
    
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
    
    public int getIdColor() {
        return idColor;
    }
    
    public void setIdColor(int idColor) {
        this.idColor = idColor;
    }
    
    public int getIdTalla() {
        return idTalla;
    }
    
    public void setIdTalla(int idTalla) {
        this.idTalla = idTalla;
    }
    
    public int getIdMarca() {
        return idMarca;
    }
    
    public void setIdMarca(int idMarca) {
        this.idMarca = idMarca;
    }
    
    public int getIdCategoria() {
        return idCategoria;
    }
    
    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }
    
    @Override
    public String toString() {
        return nombre + " - $" + precio;
    }
}