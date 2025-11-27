package entidades;

public class Persona {
    private String dni;
    private String nombres;
    private String apellidos;

    // Constructor
    public Persona(String dni, String nombres, String apellidos) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    // Getters y Setters
    public String getDni() { 
        return dni; 
    }
    public void setDni(String dni){
        this.dni = dni;
    }
    public String getNombres() { 
        return nombres; 
    }
    public void setNombres(String nombres){
        this.nombres = nombres;
    }
    public String getApellidos() { 
        return apellidos; 
    }
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }

    // Método ToString
    
    public String mostrarInfo() {
        return "DNI: " + dni + ", Nombre: " + nombres + " " + apellidos;
    }
}

