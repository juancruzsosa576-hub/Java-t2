public class Estudiante extends Persona {
    private String carrera;
    private Materia[] materias;

    public Estudiante(String nombre, String apellido, int edad, String documento, String carrera, Materia[] materias) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.materias = materias;
    }

    public String getCarrera() { return carrera; }
    public Materia[] getMaterias() { return materias; }

    // --- Promedio recursivo ---
    public double getPromedioRecursivo() {
        return calcularPromedioRecursivo(materias, 0);
    }

    public static double calcularPromedioRecursivo(Materia[] materias, int indice) {
        if (materias == null || materias.length == 0) return 0;
        if (indice == materias.length - 1) return materias[indice].getNota();
        return (materias[indice].getNota() + calcularPromedioRecursivo(materias, indice + 1)) / (materias.length - indice);
    }

    // --- Promedio iterativo ---
    public double calcularPromedioIterativo() {
        if (materias == null || materias.length == 0) return 0;
        double suma = 0;
        for (Materia m : materias) {
            suma += m.getNota();
        }
        return suma / materias.length;
    }

    @Override
    public String toString() {
        return getNombre() + " " + getApellido() + " (" + carrera + ")";
    }
}
