package entidades;

public class Habitacion {
    private int numero;
    private String tipo; // Simple, Doble, Suite
    private int capacidadMax;
    protected double precioNocheBase;
    private String estado; // Limpia, Sucia

    // Constructor
    public Habitacion(int numero, String tipo, int capacidadMax, double precioNocheBase) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidadMax = capacidadMax;
        this.precioNocheBase = precioNocheBase;
        this.estado = "Limpia"; // Estado inicial por defecto
    }

    // Getters y Setters
    public int getNumero() { 
        return numero; 
    }
    public void setNumero(int numero){
        this.numero = numero;
    }
    public String getTipo() { 
        return tipo; 
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    public int getCapacidadMax(){
        return capacidadMax;
    }
    public void setCapacidadMax(int capacidadMax){
        this.capacidadMax = capacidadMax;
    }
    public double getPrecioNocheBase() { 
        return precioNocheBase; 
    }
    public void setPrecioNocheBase(double precioNocheBase){
        this.precioNocheBase = precioNocheBase;
    }
    public String getEstado() { 
        return estado; 
    }
    public void setEstado(String estado) { 
        this.estado = estado; 
    }
    
    //Otros metodos
    
    public String mostrarInfo() {
        return "Numero: " + numero + ", Tipo: " + tipo + ", Capacidad Maxima: " + capacidadMax + ", Precio Base: "+ precioNocheBase+ ", Estado: "+ estado;
    }
    
    public double precioNocheTotal(){
        return precioNocheBase;
    }
        
}

