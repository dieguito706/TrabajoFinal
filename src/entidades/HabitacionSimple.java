
package entidades;

public class HabitacionSimple extends Habitacion {
    private double precioNocheTotal;

    public HabitacionSimple(int numero, String tipo, int capacidadMax, double precioNocheBase) {
        super(numero, tipo, capacidadMax, precioNocheBase);
        precioNocheTotal = precioNocheBase;
    }

    
    @Override
    
    public double precioNocheTotal(){
     precioNocheTotal = precioNocheBase;
     return precioNocheTotal;       
    }

@Override
    public String mostrarInfo() {
        return super.mostrarInfo() + ", Precio Total por Noche: " + precioNocheTotal();
    }    
}
