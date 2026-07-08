package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.dao.ProfesorDAO;
import org.example.modelo.Alumno;
import org.example.modelo.Profesor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Menu {
    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
    static AlumnoDAO alumnoDAO = new AlumnoDAO();
    static Alumno alumno = new Alumno();
    static ProfesorDAO profesorDAO = new ProfesorDAO();
    static Profesor profesor = new Profesor();
    //==========================================
    // ALUMNOS
    //==========================================
    public static void inscribir() throws IOException {

        System.out.println("Numero de expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));

        System.out.println("Nombre: ");
        alumno.setNombre(leer.readLine());

        System.out.println("Edad: ");
        alumno.setEdad(Integer.parseInt(leer.readLine()));

        System.out.println("Carrera (TI, QUI, MEC, MKT, IA): ");
        alumno.setCarrera(leer.readLine());

        System.out.println("Cuatrimestre: ");
        alumno.setCuatrimestre(Integer.parseInt(leer.readLine()));

        alumnoDAO.nuevoAlumno(alumno);

    }

    public static void mostrar() {

        ArrayList<Alumno> alumnos = alumnoDAO.extraerAlumnos();

        System.out.println();
        System.out.println("========== LISTA DE ALUMNOS ==========");

        for (Alumno alumno1 : alumnos) {

            System.out.println(alumno1);

        }

    }

    public static void modificar() throws IOException {

        System.out.println("Numero de expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));

        System.out.println("Nuevo nombre: ");
        alumno.setNombre(leer.readLine());

        System.out.println("Nueva edad: ");
        alumno.setEdad(Integer.parseInt(leer.readLine()));

        System.out.println("Nueva carrera: ");
        alumno.setCarrera(leer.readLine());

        System.out.println("Nuevo cuatrimestre: ");
        alumno.setCuatrimestre(Integer.parseInt(leer.readLine()));

        alumnoDAO.actualizarAlumno(alumno);

    }

    public static void borrar() throws IOException {

        System.out.println("Numero de expediente: ");

        alumnoDAO.eliminarAlumno(Integer.parseInt(leer.readLine()));

    }

    public static void buscar() throws IOException {

        System.out.println("Numero de expediente: ");

        Alumno alumno1 = alumnoDAO.buscarAlumno(Integer.parseInt(leer.readLine()));

        if (alumno1 != null) {

            System.out.println(alumno1);

        } else {

            System.out.println("Alumno no encontrado.");

        }

    }
    //==========================================
    // PROFESORES
    //==========================================
    public static void inscribirProfesor() throws IOException {

        System.out.println("Numero de empleado: ");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));

        System.out.println("Nombre: ");
        profesor.setNombre(leer.readLine());

        System.out.println("Edad: ");
        profesor.setEdad(Integer.parseInt(leer.readLine()));

        System.out.println("Especialidad: ");
        profesor.setEspecialidad(leer.readLine());

        profesorDAO.nuevoProfesor(profesor);

    }

    public static void mostrarProfesores() {

        ArrayList<Profesor> profesores = profesorDAO.extraerProfesores();

        System.out.println();
        System.out.println("========== LISTA DE PROFESORES ==========");

        for (Profesor profesor1 : profesores) {

            System.out.println(profesor1);

        }

    }

    public static void modificarProfesor() throws IOException {

        System.out.println("Numero de empleado: ");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));

        System.out.println("Nuevo nombre: ");
        profesor.setNombre(leer.readLine());

        System.out.println("Nueva edad: ");
        profesor.setEdad(Integer.parseInt(leer.readLine()));

        System.out.println("Nueva especialidad: ");
        profesor.setEspecialidad(leer.readLine());

        profesorDAO.actualizarProfesor(profesor);

    }

    public static void borrarProfesor() throws IOException {

        System.out.println("Numero de empleado: ");

        profesorDAO.eliminarProfesor(Integer.parseInt(leer.readLine()));

    }

    public static void buscarProfesor() throws IOException {

        System.out.println("Numero de empleado: ");

        Profesor profesor1 = profesorDAO.buscarProfesor(Integer.parseInt(leer.readLine()));

        if (profesor1 != null) {

            System.out.println(profesor1);

        } else {

            System.out.println("Profesor no encontrado.");

        }

    }
    //==========================================
    // MENU PROFESORES
    //==========================================

    public static void menuProfesores() throws IOException {

        int opcion = 0;

        while (opcion != 6) {

            System.out.println();
            System.out.println("=================================");
            System.out.println("       MODULO PROFESORES");
            System.out.println("=================================");
            System.out.println("1. Agregar profesor");
            System.out.println("2. Mostrar profesores");
            System.out.println("3. Modificar profesor");
            System.out.println("4. Eliminar profesor");
            System.out.println("5. Buscar profesor");
            System.out.println("6. Regresar");
            System.out.print("Opcion: ");

            opcion = Integer.parseInt(leer.readLine());

            switch (opcion) {

                case 1:
                    inscribirProfesor();
                    break;

                case 2:
                    mostrarProfesores();
                    break;

                case 3:
                    modificarProfesor();
                    break;

                case 4:
                    borrarProfesor();
                    break;

                case 5:
                    buscarProfesor();
                    break;

                case 6:
                    System.out.println("Regresando al menu principal...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        }

    }

    //==========================================
    // MENU PRINCIPAL
    //==========================================

    public static void menu() throws IOException {

        int opcion = 0;

        while (opcion != 7) {

            System.out.println();
            System.out.println("=================================");
            System.out.println("        UNIVERSIDAD");
            System.out.println("=================================");
            System.out.println("1. Inscribir alumno");
            System.out.println("2. Mostrar alumnos");
            System.out.println("3. Modificar alumno");
            System.out.println("4. Eliminar alumno");
            System.out.println("5. Buscar alumno");
            System.out.println("6. Modulo profesores");
            System.out.println("7. Salir");
            System.out.print("Opcion: ");

            opcion = Integer.parseInt(leer.readLine());

            switch (opcion) {

                case 1:
                    inscribir();
                    break;

                case 2:
                    mostrar();
                    break;

                case 3:
                    modificar();
                    break;

                case 4:
                    borrar();
                    break;

                case 5:
                    buscar();
                    break;

                case 6:
                    menuProfesores();
                    break;

                case 7:
                    System.out.println("Gracias por usar el sistema.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        }

    }

}