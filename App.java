public class App {
    public static void main(String[] args) {
     Materia[] materiasJuan = {
    new Materia("Matemática", 7, 8.5),
    new Materia("Programación", 9, 9.0),
    new Materia("Base de Datos", 8, 7.5)
};

Materia[] materiasAna = {
    new Materia("Programación", 10, 9.5),
    new Materia("Matemática", 9, 8.0)
};


        Estudiante e1 = new Estudiante("Juan", "Pérez", 21, "40111222", "Sistemas", materiasJuan);
        Estudiante e2 = new Estudiante("Ana", "López", 22, "42111333", "Sistemas", materiasAna);
        Estudiante e3 = new Estudiante("Luis", "Gómez", 23, "43111444", "Derecho", materiasJuan);

        Universidad u = new Universidad();
        u.agregarMiembro(e1);
        u.agregarMiembro(e2);
        u.agregarMiembro(e3);

        Estudiante[] estudiantes = u.obtenerEstudiantes();

        System.out.println("Promedio recursivo de Juan: " + e1.getPromedioRecursivo());
        System.out.println("Promedio iterativo de Ana: " + e2.calcularPromedioIterativo());

        System.out.println("\nCantidad de estudiantes en Sistemas (recursivo): "
                + Universidad.contarEstudiantesRecursivo(estudiantes, "Sistemas", 0));
        System.out.println("Cantidad de estudiantes en Sistemas (iterativo): "
                + Universidad.contarEstudiantesIterativo(estudiantes, "Sistemas"));

        System.out.println("\nBuscar estudiante por documento (recursivo): "
                + Universidad.buscarEstudianteRecursivo(estudiantes, "43111444", 0));
        System.out.println("Buscar estudiante por documento (iterativo): "
                + Universidad.buscarEstudianteIterativo(estudiantes, "43111444"));

        System.out.println("\n--- Ordenamiento por apellido ---");
        Universidad.ordenarEstudiantesPorApellido(estudiantes);
        for (Estudiante e : estudiantes) {
            System.out.println(e.getApellido());
        }

        System.out.println("\n--- Búsqueda binaria ---");
        int pos = Universidad.busquedaBinariaEstudiantes(estudiantes, "López");
        System.out.println("López encontrado en posición: " + pos);
    }
}
