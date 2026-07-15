package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Alumno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AlumnoDAO {

    //=========================
    // INSERTAR
    //=========================

    public boolean inscribirAlumno(Alumno alumno) {

        boolean registrado = false;

        String sql = "INSERT INTO alumnos VALUES (?,?,?,?,?,?,?,?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, alumno.getNumExpediente());
            stm.setString(2, alumno.getNombre());
            stm.setString(3, alumno.getCurp());
            stm.setInt(4, alumno.getEdad());
            stm.setString(5, alumno.getCarrera());
            stm.setInt(6, alumno.getCuatrimestre());
            stm.setString(7, alumno.getGrupo());
            stm.setDouble(8, alumno.getPromedio());

            stm.executeUpdate();

            registrado = true;

            System.out.println("Alumno agregado correctamente.");

        } catch (SQLException err) {

            System.out.println("Error al agregar alumno: " + err.getMessage());

        }

        return registrado;

    }

    //=========================
    // MOSTRAR
    //=========================

    public static ArrayList<Alumno> extraerAlumnos() {

        ArrayList<Alumno> alumnos = new ArrayList<>();

        String sql = "SELECT * FROM alumnos";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {
                alumnos.add(mapearAlumno(rs));
            }

        } catch (SQLException err) {

            System.out.println("Error al obtener alumnos: " + err.getMessage());

        }

        return alumnos;

    }

    //=========================
    // MODIFICAR
    //=========================

    public boolean actualizar(Alumno alumno) {

        boolean actualizado = false;

        String sql = "UPDATE alumnos SET nombre=?, curp=?, edad=?, carrera=?, " +
                "cuatrimestre=?, grupo=?, promedio=? WHERE numExpediente=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setString(1, alumno.getNombre());
            stm.setString(2, alumno.getCurp());
            stm.setInt(3, alumno.getEdad());
            stm.setString(4, alumno.getCarrera());
            stm.setInt(5, alumno.getCuatrimestre());
            stm.setString(6, alumno.getGrupo());
            stm.setDouble(7, alumno.getPromedio());
            stm.setInt(8, alumno.getNumExpediente());

            stm.executeUpdate();

            actualizado = true;

            System.out.println("Alumno actualizado correctamente.");

        } catch (SQLException err) {

            System.out.println("Error al actualizar alumno: " + err.getMessage());

        }

        return actualizado;

    }

    //=========================
    // ELIMINAR
    //=========================

    public boolean darBaja(int numExpediente) {

        boolean eliminado = false;

        String sql = "DELETE FROM alumnos WHERE numExpediente=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, numExpediente);

            stm.executeUpdate();

            eliminado = true;

            System.out.println("Alumno dado de baja correctamente.");

        } catch (SQLException err) {

            System.out.println("Error al dar de baja al alumno: " + err.getMessage());

        }
        return eliminado;
    }

    //=========================
    // BUSCAR
    //=========================

    public static Alumno buscar(int numExpediente) {

        Alumno alumno = null;

        String sql = "SELECT * FROM alumnos WHERE numExpediente=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, numExpediente);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    alumno = mapearAlumno(rs);
                }
            }

        } catch (SQLException err) {
            System.out.println("Error al buscar alumno: " + err.getMessage());
        }
        return alumno;
    }

    //=========================
    // AUXILIAR
    //=========================

    private static Alumno mapearAlumno(ResultSet rs) throws SQLException {

        Alumno alumno = new Alumno();

        alumno.setNumExpediente(rs.getInt("numExpediente"));
        alumno.setNombre(rs.getString("nombre"));
        alumno.setCurp(rs.getString("curp"));
        alumno.setEdad(rs.getInt("edad"));
        alumno.setCarrera(rs.getString("carrera"));
        alumno.setCuatrimestre(rs.getInt("cuatrimestre"));
        alumno.setGrupo(rs.getString("grupo"));
        alumno.setPromedio(rs.getDouble("promedio"));

        return alumno;
    }
}
