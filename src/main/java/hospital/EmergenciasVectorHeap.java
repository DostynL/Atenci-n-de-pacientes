package hospital;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class EmergenciasVectorHeap {

    public static void main(String[] args) {
        VectorHeap<Paciente> cola = new VectorHeap<>();

        // Leer pacientes.txt
        try (BufferedReader br = new BufferedReader(new FileReader("pacientes.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 3) {
                    String nombre = partes[0].trim();
                    String sintoma = partes[1].trim();
                    char codigo = partes[2].trim().charAt(0);
                    cola.add(new Paciente(nombre, sintoma, codigo));
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo pacientes.txt: " + e.getMessage());
            return;
        }

        // Atender pacientes en orden de prioridad
        System.out.println("=== SISTEMA DE EMERGENCIAS ===");
        System.out.println("Atendiendo pacientes por prioridad:\n");
        while (!cola.isEmpty()) {
            Paciente p = cola.remove();
            System.out.println("Atendiendo: " + p);
        }
    }
}