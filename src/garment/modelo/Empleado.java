/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.modelo;

public class Empleado {
    private int idEmpleado;
    private String puesto;
    private Persona persona;
    
    public Empleado() {
    }
    
    public Empleado(int idEmpleado, String puesto, Persona persona) {
        this.idEmpleado = idEmpleado;
        this.puesto = puesto;
        this.persona = persona;
    }
    
    public int getIdEmpleado() {
        return idEmpleado;
    }
    
    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }
    
    public String getPuesto() {
        return puesto;
    }
    
    public void setPuesto(String puesto) {
        this.puesto = puesto;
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
        return "Empleado #" + idEmpleado;
    }
    
    @Override
public String toString() {
    return getPersona() != null ? getPersona().getNombres() + " " + getPersona().getApellidoPaterno() + " - " + getPuesto() : getPuesto();
}
}