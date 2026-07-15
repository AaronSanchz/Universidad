package org.example.modelo;

public abstract class PersonaUT {

    private String nombre;
    private String curp;
    private int edad;

    public PersonaUT() {
    }

    public PersonaUT(String nombre, String curp, int edad) {
        setNombre(nombre);
        setCurp(curp);
        setEdad(edad);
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

    public String getCurp() {
        return curp;
    }

    public void setCurp(String curp) {
        if (curp != null && curp.trim().length() == 18) {
            this.curp = curp.trim().toUpperCase();
        } else {
            System.out.println("CURP no valida. Debe tener 18 caracteres.");
        }
    }

    public int getEdad() {
        return edad;
    }

    // Validacion base. Alumno y Profesor sobrescriben este metodo
    // para aplicar su propio rango valido de edad.
    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("Edad no valida.");
        }
    }

    /**
     * Metodo abstracto que obliga a cada subclase a definir
     * su propio tipo de persona (polimorfismo).
     */
    public abstract String mostrarTipoPersona();

    @Override
    public String toString() {
        return mostrarTipoPersona() +
                "\nNombre: " + nombre +
                "\nCURP: " + curp +
                "\nEdad: " + edad;
    }
}
