
package entidades;

public class Autenticacion {
    //Atributos
    private String[] RegistroUsername;
    private String[] RegistroPassword;
    private int MAX;
    private int nroUser;
    private int nroPassword;
    
    //Constructor
    public Autenticacion(RegistroEmpleado RegistroEmpleados){
        MAX = 100;
        RegistroUsername = new String[MAX];
        RegistroPassword = new String[MAX];
        nroUser = 2;
        nroPassword = 2;
        RegistroUsername[0] = RegistroEmpleados.getListaEmpleados()[0].getUser();
        RegistroUsername[1] = RegistroEmpleados.getListaEmpleados()[1].getUser();
        RegistroPassword[0] = RegistroEmpleados.getListaEmpleados()[0].getPassword();
        RegistroPassword[1] = RegistroEmpleados.getListaEmpleados()[1].getPassword();
        
    }
    
    //Otros Metodos
    public String Autenticar(String username, String password){
        for (int i = 0; i < this.nroUser; i++) {
            if(this.RegistroUsername[i].equals(username) && this.RegistroPassword[i].equals(password)){
                return "Autenticacion valida";
            }
            
        }
        return "";
    }
    
    public void añadirUserPassword(Empleado empleado){
     if(nroUser<MAX && nroPassword<MAX){
        RegistroUsername[nroUser]= empleado.getUser();
        RegistroPassword[nroPassword]= empleado.getPassword();
        nroUser++;
        nroPassword++;
       }
       else{
               System.out.println("Error: nos es posible agregar más usuarios");
        
       }
    }
    
    public void eliminarUserPassword(String dni, RegistroEmpleado RegistroEmpleados){
        int j = -1;
        for (int i = 0; i < RegistroEmpleados.longitud(); i++) {
            if((RegistroEmpleados.getListaEmpleados()[i].getDni()).equals(dni)){
              j = i;
            }    
        }
        if(j != -1){
            for (int i = j; i < nroUser && i < nroPassword; i++) {
                RegistroUsername[i] = RegistroUsername[i+1];
                RegistroPassword[i] = RegistroPassword[i+1];
            }
            System.out.println("Se ha eliminado al usuario");
            nroUser--;
            nroPassword--;
        }
        else{
            System.out.println("No se encontro al usuario indicado");
        }              
    }
    
     public void modificarUserPassword(String username, String password, int i){
        
        RegistroUsername[i] = username;
        RegistroPassword[i] = password;
    }

}
