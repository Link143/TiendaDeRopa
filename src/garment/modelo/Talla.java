/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.modelo;

public class Talla {
    private int idTalla;
    private String nombreTalla;
    
    public Talla() {
    }
    
    public Talla(int idTalla, String nombreTalla) {
        this.idTalla = idTalla;
        this.nombreTalla = nombreTalla;
    }
    
    public int getIdTalla() {
        return idTalla;
    }
    
    public void setIdTalla(int idTalla) {
        this.idTalla = idTalla;
    }
    
    public String getNombreTalla() {
        return nombreTalla;
    }
    
    public void setNombreTalla(String nombreTalla) {
        this.nombreTalla = nombreTalla;
    }
    
    @Override
    public String toString() {
        return nombreTalla;
    }
}