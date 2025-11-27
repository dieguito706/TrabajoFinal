package entidades;

public class Empleado extends Persona {
    private String rol; // "Administrador" o "Recepcionista"
    private String username;
    private String password;
    // Constructor
    public Empleado(String dni, String nombres, String apellidos, String rol, String username, String password) {
        super(dni, nombres, apellidos);
    
        this.rol = rol;
        this.username = username;
        this.password = password;
    }

    // Getters y Setters
    
    public String getRol() { 
        return rol; 
    }
    public void setRol(String rol){
        this.rol = rol;
    }
    
    public String getUser(){
        return username;
    }
    
    public void setUser(String username){
        this.username = username;
    }
    
    public String getPassword(){
        return password;
    }
    
    public void setPassword(String password){
        this.password = password;
    }

   @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + ", Rol: " + rol;
    }

    
}
