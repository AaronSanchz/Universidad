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

    public boolean nuevoAlumno(Alumno alumno){

        boolean registrado = false;

        String sql = "INSERT INTO alumnos VALUES (?,?,?,?,?)";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){

            stm.setInt(1, alumno.getNumExpediente());
            stm.setString(2, alumno.getNombre());
            stm.setInt(3, alumno.getEdad());
            stm.setString(4, alumno.getCarrera());
            stm.setInt(5, alumno.getCuatrimestre());

            stm.executeUpdate();

            registrado = true;

            System.out.println("Alumno agregado correctamente.");

        }catch(SQLException err){

            System.out.println("Error al agregar alumno: " + err.getMessage());

        }

        return registrado;

    }

    //=========================
    // MOSTRAR
    //=========================

    public ArrayList<Alumno> extraerAlumnos(){

        ArrayList<Alumno> alumnos = new ArrayList<>();

        String sql = "SELECT * FROM alumnos";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql);
            ResultSet rs = stm.executeQuery()){

            while(rs.next()){

                Alumno alumno = new Alumno();

                alumno.setNumExpediente(rs.getInt("numExpediente"));
                alumno.setNombre(rs.getString("nombre"));
                alumno.setEdad(rs.getInt("edad"));
                alumno.setCarrera(rs.getString("carrera"));
                alumno.setCuatrimestre(rs.getInt("cuatrimestre"));

                alumnos.add(alumno);

            }

        }catch(SQLException err){

            System.out.println("Error al obtener alumnos: " + err.getMessage());

        }

        return alumnos;

    }

    //=========================
    // MODIFICAR
    //=========================

    public boolean actualizarAlumno(Alumno alumno){

        boolean actualizado = false;

        String sql = "UPDATE alumnos SET nombre=?, edad=?, carrera=?, cuatrimestre=? WHERE numExpediente=?";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){

            stm.setString(1, alumno.getNombre());
            stm.setInt(2, alumno.getEdad());
            stm.setString(3, alumno.getCarrera());
            stm.setInt(4, alumno.getCuatrimestre());
            stm.setInt(5, alumno.getNumExpediente());

            stm.executeUpdate();

            actualizado = true;

            System.out.println("Alumno actualizado correctamente.");

        }catch(SQLException err){

            System.out.println("Error al actualizar alumno: " + err.getMessage());

        }

        return actualizado;

    }

    //=========================
    // ELIMINAR
    //=========================

    public boolean eliminarAlumno(int numExpediente){

        boolean eliminado = false;

        String sql = "DELETE FROM alumnos WHERE numExpediente=?";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){

            stm.setInt(1, numExpediente);

            stm.executeUpdate();

            eliminado = true;

            System.out.println("Alumno eliminado correctamente.");

        }catch(SQLException err){

            System.out.println("Error al eliminar alumno: " + err.getMessage());

        }
        return eliminado;
    }

    //=========================
    // BUSCAR
    //=========================

    public Alumno buscarAlumno(int numExpediente){

        Alumno alumno = null;

        String sql = "SELECT * FROM alumnos WHERE numExpediente=?";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){

            stm.setInt(1, numExpediente);

            ResultSet rs = stm.executeQuery();

            if(rs.next()){

                alumno = new Alumno();

                alumno.setNumExpediente(rs.getInt("numExpediente"));
                alumno.setNombre(rs.getString("nombre"));
                alumno.setEdad(rs.getInt("edad"));
                alumno.setCarrera(rs.getString("carrera"));
                alumno.setCuatrimestre(rs.getInt("cuatrimestre"));
            }

        }catch(SQLException err){
            System.out.println("Error al buscar alumno: " + err.getMessage());
        }
        return alumno;
    }
}