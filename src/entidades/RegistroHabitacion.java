
package entidades;

public class RegistroHabitacion {
    //Atributos
    private int nroHabitacion;
    protected Habitacion[]RegistroHabitaciones;
    private int MAX;
    
    //Constructor
    public RegistroHabitacion(){
        nroHabitacion = 0;
        MAX = 100;
        RegistroHabitaciones = new Habitacion[MAX];
        
    }
    //Getters
    public Habitacion[]getListaHabitacion(){
        return RegistroHabitaciones;
    }
    
    //Otros Metodos
    public String registrarHabitaciones(Habitacion habitacion){
       if(nroHabitacion<MAX){
        RegistroHabitaciones[nroHabitacion]= habitacion;
        if((RegistroHabitaciones[nroHabitacion].getTipo()).equals("Simple")){
            RegistroHabitaciones[nroHabitacion] = new HabitacionSimple(RegistroHabitaciones[nroHabitacion].getNumero(),RegistroHabitaciones[nroHabitacion].getTipo(), RegistroHabitaciones[nroHabitacion].getCapacidadMax(),RegistroHabitaciones[nroHabitacion].getPrecioNocheBase());
        }
        else if((RegistroHabitaciones[nroHabitacion].getTipo()).equals("Doble")){
            RegistroHabitaciones[nroHabitacion] = new HabitacionDoble(RegistroHabitaciones[nroHabitacion].getNumero(),RegistroHabitaciones[nroHabitacion].getTipo(), RegistroHabitaciones[nroHabitacion].getCapacidadMax(),RegistroHabitaciones[nroHabitacion].getPrecioNocheBase());
        }
        else if((RegistroHabitaciones[nroHabitacion].getTipo()).equals("Suite")){
            RegistroHabitaciones[nroHabitacion] = new HabitacionSuite(RegistroHabitaciones[nroHabitacion].getNumero(),RegistroHabitaciones[nroHabitacion].getTipo(), RegistroHabitaciones[nroHabitacion].getCapacidadMax(),RegistroHabitaciones[nroHabitacion].getPrecioNocheBase());
        }     
        nroHabitacion++;
        return "";
       }
       else{
           return "Error: nos es posible agregar más habitaciones";
       }
    }
    
    public String eliminarHabitaciones(int numero){
        int j = -1;
        for (int i = 0; i < nroHabitacion; i++) {
            if((RegistroHabitaciones[i].getNumero()) == numero){
                j = i;
            }
            
        }
        if(j != -1){
            for (int i = j; i < nroHabitacion; i++) {
                RegistroHabitaciones[i] = RegistroHabitaciones[i+1];
            }
            nroHabitacion--;
            return "";
        }
        else{
            return "No se encontro la habitacion solicitada";
        }  
    }
    
    public String modificarHabitaciones(int numero, int nuevoNumero, String tipo, int capacidadMax, double precioNocheBase){
        int j = -1;
        for (int i = 0; i < nroHabitacion; i++) {
            if((RegistroHabitaciones[i].getNumero()) == numero){
                j = i;
            }
            
        }
        if(j != -1){
         RegistroHabitaciones[j].setNumero(nuevoNumero);
         RegistroHabitaciones[j].setTipo(tipo);
         RegistroHabitaciones[j].setCapacidadMax(capacidadMax);
         RegistroHabitaciones[j].setPrecioNocheBase(precioNocheBase);
         
         
         if((RegistroHabitaciones[j].getTipo()).equals("Simple")){
            RegistroHabitaciones[j] = new HabitacionSimple(RegistroHabitaciones[j].getNumero(),RegistroHabitaciones[j].getTipo(), RegistroHabitaciones[j].getCapacidadMax(),RegistroHabitaciones[j].getPrecioNocheBase());
         }
         else if((RegistroHabitaciones[j].getTipo()).equals("Doble")){
            RegistroHabitaciones[j] = new HabitacionDoble(RegistroHabitaciones[j].getNumero(),RegistroHabitaciones[j].getTipo(), RegistroHabitaciones[j].getCapacidadMax(),RegistroHabitaciones[j].getPrecioNocheBase());
         }
         else if((RegistroHabitaciones[j].getTipo()).equals("Suite")){
            RegistroHabitaciones[j] = new HabitacionSuite(RegistroHabitaciones[j].getNumero(),RegistroHabitaciones[j].getTipo(), RegistroHabitaciones[j].getCapacidadMax(),RegistroHabitaciones[j].getPrecioNocheBase());
         }
         return "";
        }
        else{
            return "No se encontro la habitacion solicitada)";
        }
    }
    
    public void mostrarInfoHabitaciones(){
        for (int i = 0; i < nroHabitacion; i++) {
            System.out.println(RegistroHabitaciones[i].mostrarInfo());
        }
    }
    
    public int longitud(){
        return nroHabitacion;
    }
}
