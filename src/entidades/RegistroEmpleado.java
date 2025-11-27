
package entidades;

public class RegistroEmpleado {
    //Atributos
    private int nroEmpleado;
    protected Empleado[]RegistroEmpleados;
    private int MAX;
    
    //Constructor
    public RegistroEmpleado(){
        nroEmpleado = 2;
        MAX = 100;
        RegistroEmpleados = new Empleado[MAX];
        RegistroEmpleados[0] = new Empleado("00", "Administrador", "principal", "Administrador", "Administrador", "ULIMA2025");
        RegistroEmpleados[1] = new Empleado("00", "Recepcionista", "principal", "Recepcionista", "Recepcionista", "ULIMA2025");
        
    }
    
    //Getters
    public Empleado[]getListaEmpleados(){
        return RegistroEmpleados;
    }
    
     //Otros Metodos
    public String RegistrarEmpleados(Empleado empleado){
       if(nroEmpleado<MAX){
        RegistroEmpleados[nroEmpleado]= empleado;
        nroEmpleado++;
        return "";
       }
       else{
               return "Error: nos es posible agregar más empleados";
        
       }
    }
    
    public String eliminarEmpleados(String dni){
        int j = -1;
        for (int i = 0; i < nroEmpleado; i++) {
            if((RegistroEmpleados[i].getDni()).equals(dni)){
                j = i;
            }
            
        }
        if(j != -1){
            for (int i = j; i < nroEmpleado; i++) {
                RegistroEmpleados[i] = RegistroEmpleados[i+1];
            }
            nroEmpleado--;

            return "Se ha eliminado al empleado";
            
        }
        else{
            return "No se encontro al empleado indicado";
        }
         
    }
    
    public String modificarEmpleados(String dni, String nuevoDni, String nombres, String apellidos, String rol, String username, String password){
        int j = -1;
        for (int i = 0; i < nroEmpleado; i++) {
            if((RegistroEmpleados[i].getDni()).equals(dni)){
                j = i;
            }
            
        }
        if(j != -1){
         RegistroEmpleados[j].setDni(nuevoDni);
         RegistroEmpleados[j].setNombres(nombres);
         RegistroEmpleados[j].setApellidos(apellidos);
         RegistroEmpleados[j].setRol(rol);
         RegistroEmpleados[j].setUser(username);
         RegistroEmpleados[j].setPassword(password);
            return "Se ha modificado al empleado";
        }
        else{
            return "No se encontro al empleado indicado";
        }
    }
    
    public void mostrarInfoEmpleados(){
        for (int i = 0; i < nroEmpleado; i++) {
            System.out.println(RegistroEmpleados[i].mostrarInfo());
        }
    }
    
    public int longitud(){
        return nroEmpleado;
    }
    
}