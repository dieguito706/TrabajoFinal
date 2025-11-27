
package entidades;

public class HabitacionSuite extends Habitacion{
    private double precioNocheTotal;
    
    public HabitacionSuite(int numero, String tipo, int capacidadMax, double precioNocheBase) {
        super(numero, tipo, capacidadMax, precioNocheBase);
        precioNocheTotal = precioNocheBase;
    }

    
    @Override
    
    public double precioNocheTotal(){
    precioNocheTotal = precioNocheBase + precioNocheBase * 0.6;
     return precioNocheTotal;       
    } 
    
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + ", Precio Total por Noche: " + precioNocheTotal();
    }    

}