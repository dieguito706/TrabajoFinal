
package entidades;

public class RegistroReservacion {
    //Atributos 
    private int nroReservacion;
    private Reservacion[]RegistroReservaciones;
    private int MAX;
    
    //Constructor
    public RegistroReservacion(){
        nroReservacion = 0;
        MAX = 100;
        RegistroReservaciones = new Reservacion[MAX];
    }
    //Getters   
    public Reservacion[]getListaReservaciones(){
        return RegistroReservaciones;
    }
    
    //Otros Metodos
    public String crearReservacion(Reservacion reservacion){
       if(nroReservacion<MAX){
        if((reservacion.validarReservacion()).equals("Se ha validado la reservacion")){
            RegistroReservaciones[nroReservacion]= reservacion;
            nroReservacion++;
            return "Se ha validado la reservacion";
        }
        else{
            return "No hay habitaciones disponibles";
        }
       }
       else{
           return "Error: nos es posible agregar más reservaciones";
       }
    }
    
    public void eliminarReservacion(String dni){
        int j = -1;
        for (int i = 0; i < nroReservacion; i++) {
            if((RegistroReservaciones[i].getHuesped().getDni()).equals(dni)){
                j = i;
            }            
        }
        if(j != -1){
            for (int i = j; i < nroReservacion; i++) {
                RegistroReservaciones[i].getHabitacionSeleccionada().setEstado("Sucia");
                RegistroReservaciones[i] = RegistroReservaciones[i+1];
            }
            nroReservacion--;
        } 
    }
    
     public int longitud(){
        return nroReservacion;
    }
}
