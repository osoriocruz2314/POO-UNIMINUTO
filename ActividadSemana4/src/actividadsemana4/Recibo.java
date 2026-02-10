package actividadsemana4;

public class Recibo {
    public void generarRecibo(Matricula matricula) {

        Estudiante est = matricula.getEstudiante();

        System.out.println("\n===== RECIBO DE MATRÍCULA =====");
        System.out.println("Estudiante: " + est.getNombres() + " " + est.getApellidos());
        System.out.println("Documento: " + est.getDocumento());
        System.out.println("Carrera: " + est.getCarrera().getNombre());
        System.out.println("Semestre: " + est.getSemestre().getNumeroSemestre());

        System.out.println("\nMaterias inscritas:");

        for (Materia materia : matricula.getMaterias()) {
            System.out.println("- " + materia.getNombre() +
                    " | Créditos: " + materia.getCreditos());
        }

        double total = matricula.calcularCosto(); // ← POLIMORFISMO

        System.out.println("\nTOTAL A PAGAR: $" + total);
    }
}
