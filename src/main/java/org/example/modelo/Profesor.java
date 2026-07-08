package org.example.modelo;

public class Profesor {

    private int numEmpleado;
    private String nombre;
    private int edad;
    private String especialidad;

    private static final String[] ESPECIALIDADES_VALIDAS = {
            "PROGRAMACION",
            "BASES DE DATOS",
            "REDES",
            "MATEMATICAS",
            "INGLES"
    };

    public Profesor() {
    }

    public Profesor(int numEmpleado, String nombre, int edad, String especialidad) {

        setNumEmpleado(numEmpleado);
        setNombre(nombre);
        setEdad(edad);
        setEspecialidad(especialidad);

    }

    public int getNumEmpleado() {
        return numEmpleado;
    }

    public void setNumEmpleado(int numEmpleado) {

        if (numEmpleado > 0) {

            this.numEmpleado = numEmpleado;

        } else {

            System.out.println("Numero de empleado no valido.");

        }

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {

        if (nombre != null && !nombre.isBlank()) {

            nombre = nombre.trim().toLowerCase();

            String[] palabras = nombre.split(" ");

            String nombreFormato = "";

            for (String palabra : palabras) {

                if (!palabra.isEmpty()) {

                    nombreFormato += Character.toUpperCase(palabra.charAt(0))
                            + palabra.substring(1) + " ";

                }

            }

            this.nombre = nombreFormato.trim();

        } else {

            System.out.println("Nombre no valido.");

        }

    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {

        if (edad >= 22 && edad <= 80) {

            this.edad = edad;

        } else {

            System.out.println("Edad no valida.");

        }

    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {

        if (validarEspecialidad(especialidad)) {

            this.especialidad = especialidad.toUpperCase();

        } else {

            System.out.println("Especialidad no valida.");

        }

    }

    public boolean validarEspecialidad(String especialidad) {

        for (String validar : ESPECIALIDADES_VALIDAS) {

            if (validar.equalsIgnoreCase(especialidad)) {

                return true;

            }

        }

        return false;

    }

    @Override
    public String toString() {

        return "Numero de empleado: " + numEmpleado +
                "\nNombre: " + nombre +
                "\nEdad: " + edad +
                "\nEspecialidad: " + especialidad +
                "\n------------------------------------------";

    }

}