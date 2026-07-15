package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.modelo.Alumno;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuAlumno {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
    static AlumnoDAO alumnoDAO = new AlumnoDAO();

    private static void inscribir() throws IOException {
        Alumno alumno = new Alumno();

        System.out.println("Numero de expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.println("CURP: ");
        alumno.setCurp(leer.readLine());
        System.out.println("Edad: ");
        alumno.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Carrera (TI, QUI, MEC, MKT, IA): ");
        alumno.setCarrera(leer.readLine());
        System.out.println("Cuatrimestre: ");
        alumno.setCuatrimestre(Integer.parseInt(leer.readLine()));
        System.out.println("Grupo: ");
        alumno.setGrupo(leer.readLine());
        System.out.println("Promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));

        alumnoDAO.inscribirAlumno(alumno);
    }

    private static void mostrar() {
        ArrayList<Alumno> alumnos = AlumnoDAO.extraerAlumnos();
        System.out.println();
        System.out.println("========== LISTA DE ALUMNOS ==========");
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
    }

    private static void actualizar() throws IOException {
        Alumno alumno = new Alumno();

        System.out.println("Numero de expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.println("Nuevo nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.println("Nueva CURP: ");
        alumno.setCurp(leer.readLine());
        System.out.println("Nueva edad: ");
        alumno.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Nueva carrera: ");
        alumno.setCarrera(leer.readLine());
        System.out.println("Nuevo cuatrimestre: ");
        alumno.setCuatrimestre(Integer.parseInt(leer.readLine()));
        System.out.println("Nuevo grupo: ");
        alumno.setGrupo(leer.readLine());
        System.out.println("Nuevo promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));

        alumnoDAO.actualizar(alumno);
    }

    private static void darBaja() throws IOException {
        System.out.println("Numero de expediente: ");
        alumnoDAO.darBaja(Integer.parseInt(leer.readLine()));
    }

    private static void buscar() throws IOException {
        System.out.println("Numero de expediente: ");
        Alumno alumno = AlumnoDAO.buscar(Integer.parseInt(leer.readLine()));
        if (alumno != null) {
            System.out.println(alumno);
        } else {
            System.out.println("Alumno no encontrado.");
        }
    }

    public static void menu() throws IOException {
        int opcion = 0;
        while (opcion != 6) {
            System.out.println();
            System.out.println("=================================");
            System.out.println("       MODULO ALUMNOS");
            System.out.println("=================================");
            System.out.println("1. Inscribir alumno");
            System.out.println("2. Mostrar alumnos");
            System.out.println("3. Actualizar alumno");
            System.out.println("4. Dar de baja alumno");
            System.out.println("5. Buscar alumno");
            System.out.println("6. Regresar");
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
