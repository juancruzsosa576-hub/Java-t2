import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private List<Estudiante> estudiantes = new ArrayList<>();

    public void agregarMiembro(Estudiante e) {
        estudiantes.add(e);
    }

    public Estudiante[] obtenerEstudiantes() {
        return estudiantes.toArray(new Estudiante[0]);
    }

    // --- Contar estudiantes recursivo ---
    public static int contarEstudiantesRecursivo(Estudiante[] estudiantes, String carrera, int indice) {
        if (indice >= estudiantes.length) return 0;
        int suma = estudiantes[indice].getCarrera().equalsIgnoreCase(carrera) ? 1 : 0;
        return suma + contarEstudiantesRecursivo(estudiantes, carrera, indice + 1);
    }

    // --- Contar estudiantes iterativo ---
    public static int contarEstudiantesIterativo(Estudiante[] estudiantes, String carrera) {
        int contador = 0;
        for (Estudiante e : estudiantes) {
            if (e.getCarrera().equalsIgnoreCase(carrera)) contador++;
        }
        return contador;
    }

    // --- Buscar estudiante recursivo ---
    public static Estudiante buscarEstudianteRecursivo(Estudiante[] estudiantes, String documento, int indice) {
        if (indice >= estudiantes.length) return null;
        if (estudiantes[indice].getDocumento().equals(documento)) return estudiantes[indice];
        return buscarEstudianteRecursivo(estudiantes, documento, indice + 1);
    }

    // --- Buscar estudiante iterativo ---
    public static Estudiante buscarEstudianteIterativo(Estudiante[] estudiantes, String documento) {
        for (Estudiante e : estudiantes) {
            if (e.getDocumento().equals(documento)) return e;
        }
        return null;
    }

    // --- Ordenar por apellido (Selection Sort) ---
    public static void ordenarEstudiantesPorApellido(Estudiante[] estudiantes) {
        for (int i = 0; i < estudiantes.length - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < estudiantes.length; j++) {
                if (estudiantes[j].getApellido().compareToIgnoreCase(estudiantes[indiceMinimo].getApellido()) < 0) {
                    indiceMinimo = j;
                }
            }
            Estudiante temp = estudiantes[i];
            estudiantes[i] = estudiantes[indiceMinimo];
            estudiantes[indiceMinimo] = temp;
        }
    }

    // --- Búsqueda binaria ---
    public static int busquedaBinariaEstudiantes(Estudiante[] estudiantes, String apellido) {
        int inicio = 0, fin = estudiantes.length - 1;
        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            int comparacion = estudiantes[medio].getApellido().compareToIgnoreCase(apellido);
            if (comparacion == 0) return medio;
            if (comparacion < 0) inicio = medio + 1;
            else fin = medio - 1;
        }
        return -1;
    }
}
