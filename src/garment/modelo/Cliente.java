/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.modelo;

public class Cliente {
    private int idCliente;
    private String cuenta;
    private Persona persona;
    
    public Cliente() {
    }
    
    public Cliente(int idCliente, String cuenta, Persona persona) {
        this.idCliente = idCliente;
        this.cuenta = cuenta;
        this.persona = persona;
    }
    
    public int getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getCuenta() {
        return cuenta;
    }
    
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }
    
    public Persona getPersona() {
        return persona;
    }
    
    public void setPersona(Persona persona) {
        this.persona = persona;
    }
    
    public String getNombreCompleto() {
        if (persona != null) {
            return persona.getNombres() + " " + persona.getApellidoPaterno();
        }
        return cuenta;
    }
    
    @Override
public String toString() {
    return getPersona() != null ? getPersona().getNombres() + " " + getPersona().getApellidoPaterno() + " (" + getCuenta() + ")" : getCuenta();
}
}