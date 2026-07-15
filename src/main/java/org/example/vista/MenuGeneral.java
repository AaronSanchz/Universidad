package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.dao.ProfesorDAO;
import org.example.modelo.PersonaUT;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuGeneral {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    public static void menu() throws IOException {
        int opcion = 0;
        while (opcion != 4) {
            System.out.println();
            System.out.println("=================================");
            System.out.println("        UNIVERSIDAD");
            System.out.println("=================================");
            System.out.println("1. Modulo alumnos");
            System.out.println("2. Modulo profesores");
            System.out.println("3. Mostrar comunidad universitaria");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(leer.readLine());
            switch (opcion) {
                case 1:
                    MenuAlumno.menu();
                    break;
                case 2:
                    MenuProfesor.menu();
                    break;
                case 3:
                    mostrarComunidadUniversitaria();
                    break;
                case 4:
                    System.out.println("Gracias por usar el sistema.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
    }

    // Recorre alumnos y profesores como una sola lista de PersonaUT.
    // Cada elemento imprime su propio toString(), que a su vez llama
    // a mostrarTipoPersona() de forma polimorfica.
    private static void mostrarComunidadUniversitaria() {

        ArrayList<PersonaUT> comunidad = new ArrayList<>();
        comunidad.addAll(AlumnoDAO.extraerAlumnos());
        comunidad.addAll(ProfesorDAO.extraerProfesores());

        System.out.println();
        System.out.println("========== COMUNIDAD UNIVERSITARIA ==========");
        for (PersonaUT persona : comunidad) {
            System.out.println(persona);
        }
    }
}
