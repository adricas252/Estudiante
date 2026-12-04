public class TestEstudiante {
    public static void main(String[] args) {
        System.out.println("--- ESTUDIANTES ---");

        Estudiante estudiante1 = new Estudiante("Ylenia", 19, 7.5);
        Estudiante estudiante2 = new Estudiante("Noa", 20, 10.0);
        Estudiante estudiante3 = new Estudiante("Charlie", 21, 9.4);

        estudiante1.mostrarInformacion();
        System.out.println("-------------------");
        estudiante2.mostrarInformacion();
        System.out.println("-------------------");
        estudiante3.mostrarInformacion();
        System.out.println("-------------------");

        try {
            System.out.println("Un estudiante con nota no válida debajo de 0...");
            Estudiante estudianteinvalido1 = new Estudiante("Elena", 19, -5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("El estudiante tiene una nota negativa, porfavor, muestra otro estudiante: " + e.getMessage());
        }

        System.out.println("-------------------");

        try {
            System.out.println("Un estudiante con nota no válida encima de 10...");
            Estudiante estudianteinvalido2 = new Estudiante("Víctor", 19, 15.0);
        } catch (IllegalArgumentException e) {
            System.out.println("El estudiante tiene una nota positiva pero demasiado alta, porfavor, muestra otro estudiante: " + e.getMessage());
        }

        System.out.println("-------------------");
        System.out.println("Total de estudiantes registrados: " + Estudiante.getTotalEstudiantes());
    }
}
