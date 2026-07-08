package org.example.modelo;

public class Alumno {

    private int numExpediente;
    private String nombre;
    private int edad;
    private String carrera;
    private int cuatrimestre;

    private static final String[] CARRERAS_VALIDAS = {
            "TI",
            "QUI",
            "MEC",
            "MKT",
            "IA"
    };

    public Alumno() {
    }

    public Alumno(int numExpediente, String nombre, int edad, String carrera, int cuatrimestre) {

        setNumExpediente(numExpediente);
        setNombre(nombre);
        setEdad(edad);
        setCarrera(carrera);
        setCuatrimestre(cuatrimestre);

    }

    public int getNumExpediente() {
        return numExpediente;
    }

    public void setNumExpediente(int numExpediente) {

        if (numExpediente > 0) {
            this.numExpediente = numExpediente;

        } else {
            System.out.println("Numero de expediente no valido.");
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
        if (edad >= 16 && edad <= 100) {
            this.edad = edad;
        } else {
            System.out.println("La edad debe estar entre 16 y 100 años.");
        }

    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        if (validarCarrera(carrera)) {
            this.carrera = carrera.toUpperCase();
        } else {

            System.out.println("Carrera no valida.");
        }
    }

    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public void setCuatrimestre(int cuatrimestre) {
        if (cuatrimestre >= 1 && cuatrimestre <= 11) {
            this.cuatrimestre = cuatrimestre;
        } else {
            System.out.println("Cuatrimestre no valido.");
        }
    }

    public boolean validarCarrera(String carrera) {
        for (String validar : CARRERAS_VALIDAS) {
            if (validar.equalsIgnoreCase(carrera)) {
                return true;
            }
        }
        return false;
    }
    @Override
    public String toString() {
        return "Numero de expediente: " + numExpediente +
                "\nNombre: " + nombre +
                "\nEdad: " + edad +
                "\nCarrera: " + carrera +
                "\nCuatrimestre: " + cuatrimestre +
                "\n------------------------------------------";
    }
}