
package entidades;

public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    
   
    public String mostrarFecha() {
        return dia+"/"+mes+"/"+anio;
    }
    
    public void pasarDiaFecha(){
        dia = dia + 1;
        if(dia>30){
            dia = dia - 30;
            mes = mes + 1;
            if(mes>12){
                mes = mes-12;
                anio = anio + 1;
            }
        }
    }
    
    
}
