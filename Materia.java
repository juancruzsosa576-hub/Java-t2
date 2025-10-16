public class Materia {
    private String nombre;
    private int creditos;
    private double nota;

    public Materia(String nombre, int creditos, double nota) {
        this.nombre = nombre;
        this.creditos = creditos;
        this.nota = nota;
    }

    public String getNombre() { return nombre; }
    public int getCreditos() { return creditos; }
    public double getNota() { return nota; }

    @Override
    public String toString() {
        return nombre + " (Créditos: " + creditos + ", Nota: " + nota + ")";
    }
}
