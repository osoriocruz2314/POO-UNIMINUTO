package actividadsemana4;

import java.util.List;

public abstract class Matricula {
    protected Estudiante estudiante;
    protected List<Materia> materias;

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante){
        this.estudiante = estudiante;
    }

    public List<Materia> getMaterias(){
        return materias;
    }

    public void setMaterias(List<Materia> materias){
        this.materias = materias;
    }

    public abstract double calcularCosto();
}
