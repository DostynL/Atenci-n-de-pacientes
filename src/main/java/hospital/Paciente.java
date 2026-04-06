package hospital;

/**
 * Clase que representa la ficha de un paciente en emergencias.
 * Implementa Comparable para ordenarse por código de emergencia (A es mayor prioridad).
 */
public class Paciente implements Comparable<Paciente> {

    private String nombre;
    private String sintoma;
    private char codigoEmergencia;

    /**
     * Constructor de Paciente.
     * @param nombre nombre del paciente
     * @param sintoma descripción del síntoma
     * @param codigoEmergencia letra de A (más urgente) a E (menos urgente)
     */
    public Paciente(String nombre, String sintoma, char codigoEmergencia) {
        this.nombre = nombre.trim();
        this.sintoma = sintoma.trim();
        this.codigoEmergencia = codigoEmergencia;
    }

    public String getNombre() { return nombre; }
    public String getSintoma() { return sintoma; }
    public char getCodigoEmergencia() { return codigoEmergencia; }

    /**
     * Compara dos pacientes por su código de emergencia.
     * A < B < C < D < E en prioridad (A es el más urgente).
     */
    @Override
    public int compareTo(Paciente otro) {
        return Character.compare(this.codigoEmergencia, otro.codigoEmergencia);
    }

    @Override
    public String toString() {
        return nombre + ", " + sintoma + ", " + codigoEmergencia;
    }
}