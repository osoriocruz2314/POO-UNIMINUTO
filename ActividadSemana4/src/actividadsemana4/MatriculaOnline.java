package actividadsemana4;

public class MatriculaOnline extends Matricula {
    @Override
    public double calcularCosto() {

        int semestre = estudiante.getSemestre().getNumeroSemestre();

        double base = 1500;

        if (semestre >= 5){
            base += base*0.05;
        }

        return base;
    }
}
