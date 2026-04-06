package hospital;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.PriorityQueue;

public class EmergenciasJCF {

    public static void main(String[] args) {
        PriorityQueue<Paciente> cola = new PriorityQueue<>();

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

        System.out.println("=== SISTEMA DE EMERGENCIAS (Java Collections) ===");
        System.out.println("Atendiendo pacientes por prioridad:\n");
        while (!cola.isEmpty()) {
            Paciente p = cola.poll();
            System.out.println("Atendiendo: " + p);
        }
    }
}