
package entidades;

public class Reservacion {
    //Atributos
    private Huesped huesped;
    protected Fecha fechaIngreso;
    protected Fecha fechaSalida;
    private String tipoHabitacion;
    private Habitacion[]RegistroHabitaciones;
    private Habitacion habitacionSeleccionada;
    //Constructor
    public Reservacion(Huesped huesped, Fecha fechaIngreso, Fecha fechaSalida, Habitacion[]habitaciones, String tipoHabitacion){
        this.huesped = huesped;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.RegistroHabitaciones = habitaciones; 
        this.tipoHabitacion = tipoHabitacion;
    }
    //Getters
    
    public Huesped getHuesped(){
        return huesped;
    }
    
    public Fecha getFechaIngreso(){
        return fechaIngreso;
    }
    
    public Fecha getFechaSalida(){
        return fechaSalida;
    }
    
    public Habitacion[] getHabitaciones(){
        return RegistroHabitaciones;
    }
    
    public Habitacion getHabitacionSeleccionada(){
        return habitacionSeleccionada;
    }
    
    //Otros Metodos
    
    public String validarReservacion(){
        int j = -1;
        for (int i = 0; i < RegistroHabitaciones.length && RegistroHabitaciones[i]!= null; i++) {       
            if((RegistroHabitaciones[i].getTipo()).equals(tipoHabitacion)&& (RegistroHabitaciones[i].getEstado()).equals("Limpia")){
                j = i;
                break;
            }              
        }
        if (j>-1){
            RegistroHabitaciones[j].setEstado("En uso");
            habitacionSeleccionada = RegistroHabitaciones[j];
            return "Se ha validado la reservacion";
        }
        else{
            return "No hay habitaciones disponibles";
        }
    }
}
