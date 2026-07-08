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

    public boolean nuevoProfesor(Profesor profesor){

        boolean registrado = false;

        String sql = "INSERT INTO profesores VALUES (?,?,?,?)";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){

            stm.setInt(1, profesor.getNumEmpleado());
            stm.setString(2, profesor.getNombre());
            stm.setInt(3, profesor.getEdad());
            stm.setString(4, profesor.getEspecialidad());

            stm.executeUpdate();

            registrado = true;

            System.out.println("Profesor agregado correctamente.");

        }catch(SQLException err){

            System.out.println("Error al agregar profesor: " + err.getMessage());

        }

        return registrado;

    }

    //=========================
    // MOSTRAR
    //=========================

    public ArrayList<Profesor> extraerProfesores(){

        ArrayList<Profesor> profesores = new ArrayList<>();

        String sql = "SELECT * FROM profesores";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql);
            ResultSet rs = stm.executeQuery()){

            while(rs.next()){

                Profesor profesor = new Profesor();

                profesor.setNumEmpleado(rs.getInt("numEmpleado"));
                profesor.setNombre(rs.getString("nombre"));
                profesor.setEdad(rs.getInt("edad"));
                profesor.setEspecialidad(rs.getString("especialidad"));

                profesores.add(profesor);

            }

        }catch(SQLException err){

            System.out.println("Error al obtener profesores: " + err.getMessage());

        }

        return profesores;

    }

    //=========================
    // MODIFICAR
    //=========================

    public boolean actualizarProfesor(Profesor profesor){

        boolean actualizado = false;

        String sql = "UPDATE profesores SET nombre=?, edad=?, especialidad=? WHERE numEmpleado=?";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){

            stm.setString(1, profesor.getNombre());
            stm.setInt(2, profesor.getEdad());
            stm.setString(3, profesor.getEspecialidad());
            stm.setInt(4, profesor.getNumEmpleado());

            stm.executeUpdate();

            actualizado = true;

            System.out.println("Profesor actualizado correctamente.");

        }catch(SQLException err){

            System.out.println("Error al actualizar profesor: " + err.getMessage());

        }

        return actualizado;

    }

    //=========================
    // ELIMINAR
    //=========================

    public boolean eliminarProfesor(int numEmpleado){

        boolean eliminado = false;

        String sql = "DELETE FROM profesores WHERE numEmpleado=?";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){

            stm.setInt(1, numEmpleado);

            stm.executeUpdate();

            eliminado = true;

            System.out.println("Profesor eliminado correctamente.");

        }catch(SQLException err){

            System.out.println("Error al eliminar profesor: " + err.getMessage());

        }

        return eliminado;

    }

    //=========================
    // BUSCAR
    //=========================

    public Profesor buscarProfesor(int numEmpleado){

        Profesor profesor = null;

        String sql = "SELECT * FROM profesores WHERE numEmpleado=?";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){

            stm.setInt(1, numEmpleado);

            ResultSet rs = stm.executeQuery();

            if(rs.next()){

                profesor = new Profesor();

                profesor.setNumEmpleado(rs.getInt("numEmpleado"));
                profesor.setNombre(rs.getString("nombre"));
                profesor.setEdad(rs.getInt("edad"));
                profesor.setEspecialidad(rs.getString("especialidad"));

            }

        }catch(SQLException err){

            System.out.println("Error al buscar profesor: " + err.getMessage());

        }

        return profesor;

    }

}