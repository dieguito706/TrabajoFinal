
package entidades;

public class Estadia {
    //Atributos
    private Reservacion[]RegistroReservaciones;
    private ServicioAdicional[]RegistroServicios;
    private double[]RegistroIngresoConsumos;
    private double[]RegistroIngresoHabitaciones;
    private double ingresosConsumosPasados;
    private double ingresosHabitacionesPasados;
    private Checkin[]RegistroCheckIns;
    private Checkout[]RegistroCheckOuts;
    private double facturacion;
    private int nroCheckIn = 0;
    private int nroCheckOut = 0;
    private int MAX = 100;
    
    
    //Constructor
    public Estadia(Reservacion[]RegistroReservaciones, ServicioAdicional[] RegistroServicios){
        this.RegistroReservaciones = RegistroReservaciones;
        
        this.RegistroIngresoConsumos = new double[MAX];
        this.RegistroCheckIns = new Checkin[MAX];
        this.RegistroCheckOuts = new Checkout[MAX];
        this.RegistroIngresoHabitaciones = new double[MAX];
        this.RegistroServicios = RegistroServicios;
    }
    
    //Getters
    public Reservacion[]getReservaciones(){
        return RegistroReservaciones;
    }
    public ServicioAdicional[]getServicios(){
        return RegistroServicios;
    }
    public double[]getIngresoConsumos(){
        return RegistroIngresoConsumos;
    }
    
    public double[]getIngresoHabitaciones(){
        return RegistroIngresoHabitaciones;
    }
    
    public double getFacturacion(){
        return facturacion;
    }
    public Checkin[]getcheckin(){
        return RegistroCheckIns;
    }
    
    //Otros Metodos
    public void registrarIngresoHuesped(Checkin checkIn){
      if(nroCheckIn<MAX){
       if(checkIn.getReservacion().getHabitacionSeleccionada()!=null){
        this.RegistroCheckIns[nroCheckIn] = checkIn;
        nroCheckIn++;
       }
      }
      else{
           System.out.println("Error: nos es posible registrar más ingresos");
      }
    }
    
    public void mostrarInfoIngresoHuesped(){
        for (int i = 0; i < nroCheckIn; i++) {
            System.out.println(RegistroCheckIns[i].mostrarInfo()+"\n");
        }   
    }
    
    public int longitudIn(){
        return nroCheckIn;
    }
    
    public void registrarSalidaHuesped(Checkout checkOut){
       if(nroCheckOut<MAX){
        if(checkOut.getCheckin().getReservacion().getHabitacionSeleccionada()!=null){
            this.RegistroCheckOuts[nroCheckOut] = checkOut;
            nroCheckOut++;
        }
       }  
    }
    
    public void mostrarInfoSalidaHuesped(){
        for (int i = 0; i < nroCheckOut && RegistroCheckOuts[i]!=null; i++) {
            System.out.println(RegistroCheckOuts[i].mostrarInfo()+"\n");
            
        }
    }
    
    public int longitudOut(){
        return nroCheckOut;
    }
    
    public double[]registrarIngresosConsumos(String dni,String nombreServicio, int cantidadServicio){
        int j = -1;
        for (int i = 0; i < RegistroReservaciones.length && RegistroReservaciones[i] !=null; i++) {
            if((RegistroReservaciones[i].getHuesped().getDni().equals(dni))){
                j = i;
            }
            
        }
        if(j!=-1){
            for (int i = 0; i < RegistroServicios.length && RegistroServicios[i]!=null; i++) {
                if((RegistroServicios[i].getNombre()).equals(nombreServicio)){
                    RegistroIngresoConsumos[j] += RegistroServicios[i].getPrecio()*cantidadServicio;
                }
            }
        }
        return RegistroIngresoConsumos;
    }
    
     public double[]eliminarIngresosConsumos(String dni){
        int j = -1;
        for (int i = 0; i < RegistroReservaciones.length && RegistroReservaciones[i]!=null; i++) {
            if((RegistroReservaciones[i].getHuesped().getDni()).equals(dni)){
                j = i;
            }            
        }
        if(j != -1){
            for (int i = j; i < RegistroIngresoConsumos.length; i++) {
                RegistroIngresoConsumos[i] = RegistroIngresoConsumos[i+1];
            }
            
        }
        
        return RegistroIngresoConsumos;
    
    }
    
    public double[]registrarIngresoHabitaciones(){
        for (int i = 0; i < RegistroReservaciones.length && RegistroReservaciones[i]!=null; i++) {
            RegistroIngresoHabitaciones[i] += RegistroReservaciones[i].getHabitacionSeleccionada().precioNocheTotal();
        }
        return RegistroIngresoHabitaciones;
    }
    
     public double[]eliminarIngresosHabitaciones(String dni){
        int j = -1;
        for (int i = 0; i < RegistroReservaciones.length && RegistroReservaciones[i]!=null; i++) {
            if((RegistroReservaciones[i].getHuesped().getDni()).equals(dni)){
                j = i;
            }            
        }
        if(j != -1){
            for (int i = j; i < RegistroIngresoHabitaciones.length; i++) {
                RegistroIngresoHabitaciones[i] = RegistroIngresoHabitaciones[i+1];
            }
            
        }
        
        return RegistroIngresoHabitaciones;
    
    }
    
    public double calcularFacturacion(String dni){
        facturacion = 0;
        for (int i = 0; i < RegistroReservaciones.length && RegistroReservaciones[i]!=null; i++) {
            if((RegistroReservaciones[i].getHuesped().getDni()).equals(dni)){
                facturacion = RegistroIngresoConsumos[i]+RegistroIngresoHabitaciones[i];
                ingresosConsumosPasados += RegistroIngresoConsumos[i];
                ingresosHabitacionesPasados += RegistroIngresoHabitaciones[i];
                
            }
        }
        return facturacion;
    }
            
}
