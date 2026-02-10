
package actividadsemana4;

public class Materia {
    private String nombre;
    private int creditos;
    private boolean estado;

    public Materia(){}

    public Materia(String nombre, int creditos, boolean perdida) {
        this.nombre = nombre;
        this.creditos = creditos;
        this.estado = perdida;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public int getCreditos(){
        return creditos;
    }

    public void setCreditos(int creditos){
        this.creditos = creditos;
    }

    public boolean esPerdida(){
        return estado;
    }

    public void setPerdida(boolean perdida){
        this.estado = perdida;
    }
}
