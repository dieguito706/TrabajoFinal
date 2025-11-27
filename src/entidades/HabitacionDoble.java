
package entidades;

public class HabitacionDoble extends Habitacion{
    private double precioNocheTotal;
    
    public HabitacionDoble(int numero, String tipo, int capacidadMax, double precioNocheBase) {
        super(numero, tipo, capacidadMax, precioNocheBase);
        precioNocheTotal = precioNocheBase;
    }

    
    @Override
    
    public double precioNocheTotal(){
     precioNocheTotal = precioNocheBase + precioNocheBase * 0.3;
     return precioNocheTotal;       
    }   
    
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + ", Precio Total por Noche: " + precioNocheTotal();
    }    
}
