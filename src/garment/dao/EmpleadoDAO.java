/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.dao;

import garment.modelo.Empleado;
import garment.modelo.Persona;
import garment.db.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    private PersonaDAO personaDAO = new PersonaDAO();

    public void insertar(Empleado empleado) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionBD.obtenerConexion();
            conn.setAutoCommit(false);

            Persona persona = empleado.getPersona();
            persona.setIdEmpleado(null);
            personaDAO.insertar(persona);
            int idPersona = persona.getIdPersona();

            String sqlEmpleado = "INSERT INTO tbl_empleado (puesto) VALUES (?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlEmpleado, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setString(1, empleado.getPuesto());
                pstmt.executeUpdate();
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) empleado.setIdEmpleado(rs.getInt(1));
                }
            }

            String sqlUpdate = "UPDATE tbl_persona SET idEmpleado = ? WHERE idPersona = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdate)) {
                pstmt.setInt(1, empleado.getIdEmpleado());
                pstmt.setInt(2, idPersona);
                pstmt.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.setAutoCommit(true);
            if (conn != null) conn.close();
        }
    }

    public void actualizar(Empleado empleado) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionBD.obtenerConexion();
            conn.setAutoCommit(false);

            String sqlEmpleado = "UPDATE tbl_empleado SET puesto = ? WHERE idEmpleado = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlEmpleado)) {
                pstmt.setString(1, empleado.getPuesto());
                pstmt.setInt(2, empleado.getIdEmpleado());
                pstmt.executeUpdate();
            }

            Persona persona = empleado.getPersona();
            persona.setIdEmpleado(empleado.getIdEmpleado());
            personaDAO.actualizar(persona);

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.setAutoCommit(true);
            if (conn != null) conn.close();
        }
    }

    public void eliminar(int idEmpleado) throws SQLException {
        Connection conn = null;
        try {
            conn = ConexionBD.obtenerConexion();
            conn.setAutoCommit(false);

            Persona persona = personaDAO.obtenerPorIdEmpleado(idEmpleado);
            if (persona != null) {
                personaDAO.eliminar(persona.getIdPersona());
            }

            String sqlEmpleado = "DELETE FROM tbl_empleado WHERE idEmpleado = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlEmpleado)) {
                pstmt.setInt(1, idEmpleado);
                pstmt.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.setAutoCommit(true);
            if (conn != null) conn.close();
        }
    }

    public List<Empleado> listar() throws SQLException {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT e.idEmpleado, e.puesto, p.idPersona, p.nombres, p.apellidoPaterno, p.apellidoMaterno, p.telefono, p.correo " +
                     "FROM tbl_empleado e INNER JOIN tbl_persona p ON e.idEmpleado = p.idEmpleado";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Persona persona = new Persona();
                persona.setIdPersona(rs.getInt("idPersona"));
                persona.setNombres(rs.getString("nombres"));
                persona.setApellidoPaterno(rs.getString("apellidoPaterno"));
                persona.setApellidoMaterno(rs.getString("apellidoMaterno"));
                persona.setTelefono(rs.getString("telefono"));
                persona.setCorreo(rs.getString("correo"));
                persona.setIdEmpleado(rs.getInt("idEmpleado"));

                Empleado emp = new Empleado();
                emp.setIdEmpleado(rs.getInt("idEmpleado"));
                emp.setPuesto(rs.getString("puesto"));
                emp.setPersona(persona);
                lista.add(emp);
            }
        }
        return lista;
    }

    public Empleado obtenerPorId(int id) throws SQLException {
        String sql = "SELECT e.idEmpleado, e.puesto, p.idPersona, p.nombres, p.apellidoPaterno, p.apellidoMaterno, p.telefono, p.correo " +
                     "FROM tbl_empleado e INNER JOIN tbl_persona p ON e.idEmpleado = p.idEmpleado WHERE e.idEmpleado = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Persona persona = new Persona();
                    persona.setIdPersona(rs.getInt("idPersona"));
                    persona.setNombres(rs.getString("nombres"));
                    persona.setApellidoPaterno(rs.getString("apellidoPaterno"));
                    persona.setApellidoMaterno(rs.getString("apellidoMaterno"));
                    persona.setTelefono(rs.getString("telefono"));
                    persona.setCorreo(rs.getString("correo"));
                    persona.setIdEmpleado(rs.getInt("idEmpleado"));

                    Empleado emp = new Empleado();
                    emp.setIdEmpleado(rs.getInt("idEmpleado"));
                    emp.setPuesto(rs.getString("puesto"));
                    emp.setPersona(persona);
                    return emp;
                }
            }
        }
        return null;
    }
}