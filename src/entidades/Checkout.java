
package entidades;

public class Checkout extends Checkin{
    
    //Atributos
    private Checkin checkin;
    
    //Constructor
    public Checkout(Reservacion reservacion, Checkin checkin) {
        super(reservacion);
        this.checkin = checkin;
    }
    
    //Getter
    public Checkin getCheckin(){
        return checkin;
    }
    
    //Otros Metodos
    @Override
    
    public String mostrarInfo(){
        if(checkin.getReservacion().getHabitacionSeleccionada()!=null){
            reservacion.getHabitacionSeleccionada().setEstado("Sucia");
            return "Salida del huesped: "+reservacion.getHuesped().getNombres()+" "+reservacion.getHuesped().getApellidos()+", DNI: "+ reservacion.getHuesped().getDni()+ "\nFecha de salida: " +reservacion.fechaSalida.mostrarFecha()+"\nHabitacion: "+reservacion.getHabitacionSeleccionada().mostrarInfo();
       
        }
        else{
            return "";
        }
    }
    
}
