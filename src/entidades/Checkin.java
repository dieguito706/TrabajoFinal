
package entidades;

public class Checkin {
    //Atributos
    protected Reservacion reservacion;
    
    //Constructor
    public Checkin(Reservacion reservacion){
        this.reservacion = reservacion;
        
    }
    
    //Getters
    public Reservacion getReservacion(){
        return reservacion;
    }
    //Otros metodos
    public String mostrarInfo(){
       if(reservacion.getHabitacionSeleccionada()!=null){
        return "Ingreso del huesped: "+reservacion.getHuesped().getNombres()+" "+reservacion.getHuesped().getApellidos()+", DNI: "+ reservacion.getHuesped().getDni()+ "\nFecha de ingreso: " + reservacion.getFechaIngreso().mostrarFecha()+"\nHabitacion: "+reservacion.getHabitacionSeleccionada().mostrarInfo();
       }
       else{
           return "";
       }
    }
}
