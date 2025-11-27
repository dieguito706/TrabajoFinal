package entidades;

public class Huesped extends Persona {
    private String datosContacto;

    // Constructor
    public Huesped(String dni, String nombres, String apellidos, String datosContacto) {
        super(dni, nombres, apellidos); // Llamada al constructor de la clase base Persona
        this.datosContacto = datosContacto;
    }

    // Getters y Setters
    public String getDatosContacto() { 
        return datosContacto; 
    }
    public void setDatosContacto(String datosContacto) { 
        this.datosContacto = datosContacto; 
    }

    // Método ToString
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo()+ ", Contacto: " + datosContacto;
    }
}
