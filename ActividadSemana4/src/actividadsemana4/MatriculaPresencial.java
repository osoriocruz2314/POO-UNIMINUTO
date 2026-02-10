package actividadsemana4;

public class MatriculaPresencial extends Matricula{
    @Override
    public double calcularCosto() {

        int semestre = estudiante.getSemestre().getNumeroSemestre();
        int valorCredito;

        if (semestre <= 3) {
            valorCredito = 20;
        } else if (semestre <= 6) {
            valorCredito = 25;
        } else {
            valorCredito = 30;
        }

        int totalCreditos = 0;

        for (Materia materia : materias) {
            totalCreditos += materia.getCreditos();
        }

        return totalCreditos*valorCredito;
    }
}
