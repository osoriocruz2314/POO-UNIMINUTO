package EjercicioB;

import java.util.List;

public class Cliente {
    private String nombre;
    private List<Amarre> amarres;

    public Cliente() {}

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Amarre> getAmarres() {
        return amarres;
    }

    public void setAmarres(List<Amarre> amarres) {
        this.amarres = amarres;
    }
}
