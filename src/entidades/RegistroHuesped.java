
package entidades;

public class RegistroHuesped {
    //Atributos 
    private int nroHuesped;
    private Huesped[]RegistroHuespedes;
    private int MAX;
    
    //Constructor
    public RegistroHuesped(){
        nroHuesped = 0;
        MAX = 100;
        RegistroHuespedes = new Huesped[MAX];
    }
    //Getters
    public Huesped[]getListaHuespedes(){
        return RegistroHuespedes;
    }
    
     //Otros metodos
    public String registrarHuespedes(Huesped huesped){
       if(nroHuesped<MAX){
        RegistroHuespedes[nroHuesped]= huesped;
        nroHuesped++;
        return "";
       }
       else{
           return "Error: nos es posible agregar más huespedes";
       }
    }
    
    public String eliminarHuespedes(String dni){
        int j = -1;
        for (int i = 0; i < nroHuesped; i++) {
            if((RegistroHuespedes[i].getDni()).equals(dni)){
                j = i;
            }            
        }
        if(j != -1){
            for (int i = j; i < nroHuesped; i++) {
                RegistroHuespedes[i] = RegistroHuespedes[i+1];
            }
            nroHuesped--;
            return "";
        }
        else{
            return "No se encontro al huesped indicado";
        }
    }
    
    public String modificarHuespedes(String dni, String nuevoDni, String nombres, String apellidos, String datosContacto){
        int j = -1;
        for (int i = 0; i < nroHuesped; i++) {
            if((RegistroHuespedes[i].getDni()).equals(dni)){
                j = i;
            }
            
        }
        if(j != -1){
         RegistroHuespedes[j].setDni(nuevoDni);
         RegistroHuespedes[j].setNombres(nombres);
         RegistroHuespedes[j].setApellidos(apellidos);
         RegistroHuespedes[j].setDatosContacto(datosContacto);
         return"";
        }
        else{
            return "No se encontro al huesped indicado";
        }
    }
    
    public void mostrarInfoHuespedes(){
        for (int i = 0; i < nroHuesped; i++) {
            System.out.println(RegistroHuespedes[i].mostrarInfo());
        }
    }
    
     public int longitud(){
        return nroHuesped;
    }
    
}

