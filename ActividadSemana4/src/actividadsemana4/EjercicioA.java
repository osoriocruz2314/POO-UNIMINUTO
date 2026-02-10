package actividadsemana4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EjercicioA {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Seleccione carrera:");
        System.out.println("1. Ingenieria");
        System.out.println("2. Derecho");
        System.out.println("3. Medicina");

        int opcionCarrera = entrada.nextInt();
        entrada.nextLine();

        Carrera carrera = new Carrera();

        if (opcionCarrera == 1) carrera.setNombre("Ingenieria");
        if (opcionCarrera == 2) carrera.setNombre("Derecho");
        if (opcionCarrera == 3) carrera.setNombre("Medicina");

        Estudiante estudiante = new Estudiante();

        System.out.print("Nombres: ");
        estudiante.setNombres(entrada.nextLine());

        System.out.print("Apellidos: ");
        estudiante.setApellidos(entrada.nextLine());

        System.out.print("Documento: ");
        estudiante.setDocumento(entrada.nextLine());

        System.out.print("Direccion: ");
        estudiante.setDireccion(entrada.nextLine());

        System.out.print("Telefono: ");
        estudiante.setTelefono(entrada.nextLine());

        System.out.print("Numero de semestre: ");
        int numeroSemestre = entrada.nextInt();

        Semestre semestre = new Semestre();
        semestre.setNumeroSemestre(numeroSemestre);

        estudiante.setSemestre(semestre);
        estudiante.setCarrera(carrera);

        Matricula matricula;

        System.out.print("El estudiante esta en curso online? (true/false): ");
        boolean esOnline = entrada.nextBoolean();

        if (esOnline) {
            matricula = new MatriculaOnline();
        } else {
            matricula = new MatriculaPresencial();
        }

        matricula.setEstudiante(estudiante);

        List<Materia> materias = new ArrayList<>();

        System.out.print("Cantidad de materias a registrar: ");
        int cantidadMaterias = entrada.nextInt();
        entrada.nextLine();

        for (int i = 0; i < cantidadMaterias; i++) {

            Materia materia = new Materia();

            System.out.println("\nMateria #" + (i + 1));

            System.out.print("Nombre: ");
            materia.setNombre(entrada.nextLine());

            System.out.print("Creditos: ");
            materia.setCreditos(entrada.nextInt());

            System.out.print("Es materia perdida? (true/false): ");
            materia.setPerdida(entrada.nextBoolean());
            entrada.nextLine();

            materias.add(materia);
        }

        matricula.setMaterias(materias);

        Recibo recibo = new Recibo();
        recibo.generarRecibo(matricula);

        entrada.close();
    }
    
}
