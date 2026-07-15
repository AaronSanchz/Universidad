package org.example.modelo;

public class Alumno extends PersonaUT implements Ensenable, Evaluable {

    private int numExpediente;
    private String carrera;
    private int cuatrimestre;
    private String grupo;
    private double promedio;

    private static final String[] CARRERAS_VALIDAS = {
            "TI",
            "QUI",
            "MEC",
            "MKT",
            "IA"
    };

    public Alumno() {
    }

    public Alumno(int numExpediente, String nombre, String curp, int edad,
                  String carrera, int cuatrimestre, String grupo, double promedio) {

        super(nombre, curp, edad);
        setNumExpediente(numExpediente);
        setCarrera(carrera);
        setCuatrimestre(cuatrimestre);
        setGrupo(grupo);
        setPromedio(promedio);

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

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        if (grupo != null && !grupo.isBlank()) {
            this.grupo = grupo.trim().toUpperCase();
        } else {
            System.out.println("Grupo no valido.");
        }
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        } else {
            System.out.println("Promedio no valido. Debe estar entre 0 y 10.");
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

    // Sobrescribe la validacion generica de PersonaUT con el
    // rango de edad propio de un alumno.
    @Override
    public void setEdad(int edad) {
        if (edad >= 16 && edad <= 100) {
            super.setEdad(edad);
        } else {
            System.out.println("La edad debe estar entre 16 y 100 años.");
        }
    }

    @Override
    public String mostrarTipoPersona() {
        return "ALUMNO";
    }

    @Override
    public String aprender() {
        return getNombre() + " esta aprendiendo en la carrera de " + carrera + ".";
    }

    @Override
    public String recibirEvaluacion() {
        return getNombre() + " tiene actualmente un promedio de " + promedio + ".";
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nNumero de expediente: " + numExpediente +
                "\nCarrera: " + carrera +
                "\nCuatrimestre: " + cuatrimestre +
                "\nGrupo: " + grupo +
                "\nPromedio: " + promedio +
                "\n------------------------------------------";
    }
}
