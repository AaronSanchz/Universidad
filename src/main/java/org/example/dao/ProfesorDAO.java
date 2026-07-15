package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Profesor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProfesorDAO {

    //=========================
    // INSERTAR
    //=========================

    public boolean agregarProfesor(Profesor profesor) {

        boolean registrado = false;

        String sql = "INSERT INTO profesores VALUES (?,?,?,?,?,?,?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, profesor.getNumEmpleado());
            stm.setString(2, profesor.getNombre());
            stm.setString(3, profesor.getCurp());
            stm.setInt(4, profesor.getEdad());
            stm.setString(5, profesor.getEspecialidad());
            stm.setString(6, profesor.getPuesto());
            stm.setDouble(7, profesor.getSueldo());

            stm.executeUpdate();

            registrado = true;

            System.out.println("Profesor agregado correctamente.");

        } catch (SQLException err) {

            System.out.println("Error al agregar profesor: " + err.getMessage());

        }

        return registrado;

    }

    //=========================
    // MOSTRAR
    //=========================

    public static ArrayList<Profesor> extraerProfesores() {

        ArrayList<Profesor> profesores = new ArrayList<>();

        String sql = "SELECT * FROM profesores";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {
                profesores.add(mapearProfesor(rs));
            }

        } catch (SQLException err) {

            System.out.println("Error al obtener profesores: " + err.getMessage());

        }

        return profesores;

    }

    //=========================
    // MODIFICAR
    //=========================

    public boolean actualizar(Profesor profesor) {

        boolean actualizado = false;

        String sql = "UPDATE profesores SET nombre=?, curp=?, edad=?, especialidad=?, " +
                "puesto=?, sueldo=? WHERE numEmpleado=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setString(1, profesor.getNombre());
            stm.setString(2, profesor.getCurp());
            stm.setInt(3, profesor.getEdad());
            stm.setString(4, profesor.getEspecialidad());
            stm.setString(5, profesor.getPuesto());
            stm.setDouble(6, profesor.getSueldo());
            stm.setInt(7, profesor.getNumEmpleado());

            stm.executeUpdate();

            actualizado = true;

            System.out.println("Profesor actualizado correctamente.");

        } catch (SQLException err) {

            System.out.println("Error al actualizar profesor: " + err.getMessage());

        }

        return actualizado;

    }

    //=========================
    // ELIMINAR
    //=========================

    public boolean darBaja(int numEmpleado) {

        boolean eliminado = false;

        String sql = "DELETE FROM profesores WHERE numEmpleado=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, numEmpleado);

            stm.executeUpdate();

            eliminado = true;

            System.out.println("Profesor dado de baja correctamente.");

        } catch (SQLException err) {

            System.out.println("Error al dar de baja al profesor: " + err.getMessage());

        }

        return eliminado;

    }

    //=========================
    // BUSCAR
    //=========================

    public static Profesor buscar(int numEmpleado) {

        Profesor profesor = null;

        String sql = "SELECT * FROM profesores WHERE numEmpleado=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, numEmpleado);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    profesor = mapearProfesor(rs);
                }
            }

        } catch (SQLException err) {

            System.out.println("Error al buscar profesor: " + err.getMessage());

        }

        return profesor;

    }

    //=========================
    // AUXILIAR
    //=========================

    private static Profesor mapearProfesor(ResultSet rs) throws SQLException {

        Profesor profesor = new Profesor();

        profesor.setNumEmpleado(rs.getInt("numEmpleado"));
        profesor.setNombre(rs.getString("nombre"));
        profesor.setCurp(rs.getString("curp"));
        profesor.setEdad(rs.getInt("edad"));
        profesor.setEspecialidad(rs.getString("especialidad"));
        profesor.setPuesto(rs.getString("puesto"));
        profesor.setSueldo(rs.getDouble("sueldo"));

        return profesor;
    }

}
