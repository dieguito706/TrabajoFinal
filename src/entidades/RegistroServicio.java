
package entidades;


public class RegistroServicio {
    //Atributos
    private int nroServicio;
    protected ServicioAdicional[] RegistroServicios;
    private int MAX;

    //Constructor
    public RegistroServicio() {
        nroServicio = 0;
        MAX = 100;
        RegistroServicios = new ServicioAdicional[MAX];
    }

    //Getters
    public ServicioAdicional[] getListaServicio() {
        return RegistroServicios;
    }

    //Registrar servicio
    public String registrarServicios(ServicioAdicional servicio) {
        if (nroServicio < MAX) {
            RegistroServicios[nroServicio] = servicio;
            nroServicio++;
            return "";
        } else {
            return "Error: no es posible agregar más servicios";
        }
    }

    //Eliminar servicio
    public String eliminarServicios(String nombre) {
        int j = -1;
        for (int i = 0; i < nroServicio; i++) {
            if (RegistroServicios[i].getNombre().equals(nombre)) {
                j = i;
                break;
            }
        }

        if (j != -1) {
            for (int i = j; i < nroServicio - 1; i++) {
                RegistroServicios[i] = RegistroServicios[i + 1];
            }
            
            nroServicio--;
            return "";
        } else {
            return "No se encontró el servicio indicado";
        }
    }

    //Modificar servicio
    public String modificarServicios(String nombre, String nuevoNombre, double precio) {
        int j = -1;
        for (int i = 0; i < nroServicio; i++) {
            if (RegistroServicios[i].getNombre().equals(nombre)&&RegistroServicios[i]!=null) {
                j = i;
                break;
            }
        }

        if (j != -1) {
            RegistroServicios[j].setNombre(nuevoNombre);
            RegistroServicios[j].setPrecio(precio);
            return "";
        } else {
            return "No se encontró el servicio indicado";
        }
    }

    //Mostrar información
    public void mostrarInfoServicios() {
        for (int i = 0; i < nroServicio&&RegistroServicios[i]!=null; i++) {
            System.out.println(RegistroServicios[i].mostrarInfo());
        }
    }

    //Longitud
    public int longitud() {
        return nroServicio;
    }
}
