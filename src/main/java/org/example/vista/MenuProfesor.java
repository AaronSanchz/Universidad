package org.example.vista;

import org.example.dao.ProfesorDAO;
import org.example.modelo.Profesor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuProfesor {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
    static ProfesorDAO profesorDAO = new ProfesorDAO();

    private static void agregar() throws IOException {
        Profesor profesor = new Profesor();

        System.out.println("Numero de empleado: ");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        profesor.setNombre(leer.readLine());
        System.out.println("CURP: ");
        profesor.setCurp(leer.readLine());
        System.out.println("Edad: ");
        profesor.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Especialidad (PROGRAMACION, BASES DE DATOS, REDES, MATEMATICAS, INGLES): ");
        profesor.setEspecialidad(leer.readLine());
        System.out.println("Puesto: ");
        profesor.setPuesto(leer.readLine());
        System.out.println("Sueldo: ");
        profesor.setSueldo(Double.parseDouble(leer.readLine()));

        profesorDAO.agregarProfesor(profesor);
    }

    private static void mostrar() {
        ArrayList<Profesor> profesores = ProfesorDAO.extraerProfesores();

        System.out.println();
        System.out.println("========== LISTA DE PROFESORES ==========");
        for (Profesor profesor : profesores) {
            System.out.println(profesor);
        }
    }

    private static void actualizar() throws IOException {
        Profesor profesor = new Profesor();

        System.out.println("Numero de empleado: ");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.println("Nuevo nombre: ");
        profesor.setNombre(leer.readLine());
        System.out.println("Nueva CURP: ");
        profesor.setCurp(leer.readLine());
        System.out.println("Nueva edad: ");
        profesor.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Nueva especialidad: ");
        profesor.setEspecialidad(leer.readLine());
        System.out.println("Nuevo puesto: ");
        profesor.setPuesto(leer.readLine());
        System.out.println("Nuevo sueldo: ");
        profesor.setSueldo(Double.parseDouble(leer.readLine()));

        profesorDAO.actualizar(profesor);
    }

    private static void darBaja() throws IOException {
        System.out.println("Numero de empleado: ");
        profesorDAO.darBaja(Integer.parseInt(leer.readLine()));
    }

    private static void buscar() throws IOException {
        System.out.println("Numero de empleado: ");
        Profesor profesor = ProfesorDAO.buscar(Integer.parseInt(leer.readLine()));
        if (profesor != null) {
            System.out.println(profesor);
        } else {
            System.out.println("Profesor no encontrado.");
        }
    }

    public static void menu() throws IOException {
        int opcion = 0;
        while (opcion != 6) {
            System.out.println();
            System.out.println("=================================");
            System.out.println("       MODULO PROFESORES");
            System.out.println("=================================");
            System.out.println("1. Agregar profesor");
            System.out.println("2. Mostrar profesores");
            System.out.println("3. Actualizar profesor");
            System.out.println("4. Dar de baja profesor");
            System.out.println("5. Buscar profesor");
            System.out.println("6. Regresar");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(leer.readLine());
            switch (opcion) {
                case 1:
                    agregar();
                    break;
                case 2:
                    mostrar();
                    break;
                case 3:
                    actualizar();
                    break;
                case 4:
                    darBaja();
                    break;
                case 5:
                    buscar();
                    break;
                case 6:
                    System.out.println("Regresando al menu principal...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
    }
}
