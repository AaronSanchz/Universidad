package org.example.modelo;

public class Profesor extends PersonaUT implements Ensenador, Evaluador {

    private int numEmpleado;
    private String especialidad;
    private String puesto;
    private double sueldo;

    private static final String[] ESPECIALIDADES_VALIDAS = {
            "PROGRAMACION",
            "BASES DE DATOS",
            "REDES",
            "MATEMATICAS",
            "INGLES"
    };

    public Profesor() {
    }

    public Profesor(int numEmpleado, String nombre, String curp, int edad,
                     String especialidad, String puesto, double sueldo) {

        super(nombre, curp, edad);
        setNumEmpleado(numEmpleado);
        setEspecialidad(especialidad);
        setPuesto(puesto);
        setSueldo(sueldo);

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

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        if (puesto != null && !puesto.isBlank()) {
            this.puesto = puesto.trim().toUpperCase();
        } else {
            System.out.println("Puesto no valido.");
        }
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        if (sueldo > 0) {
            this.sueldo = sueldo;
        } else {
            System.out.println("Sueldo no valido.");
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

    // Sobrescribe la validacion generica de PersonaUT con el
    // rango de edad propio de un profesor.
    @Override
    public void setEdad(int edad) {
        if (edad >= 22 && edad <= 80) {
            super.setEdad(edad);
        } else {
            System.out.println("Edad no valida.");
        }
    }

    @Override
    public String mostrarTipoPersona() {
        return "PROFESOR";
    }

    @Override
    public String ensenar() {
        return getNombre() + " imparte clases de " + especialidad + ".";
    }

    @Override
    public String evaluar() {
        return getNombre() + " evalua el desempeño de sus alumnos.";
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nNumero de empleado: " + numEmpleado +
                "\nEspecialidad: " + especialidad +
                "\nPuesto: " + puesto +
                "\nSueldo: " + sueldo +
                "\n------------------------------------------";
    }
}
