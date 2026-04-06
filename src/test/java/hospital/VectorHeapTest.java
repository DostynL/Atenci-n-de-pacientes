package hospital;

import org.junit.Test;
import static org.junit.Assert.*;

public class VectorHeapTest {

    @Test
    public void testHeapIniciaVacio() {
        VectorHeap<Paciente> heap = new VectorHeap<>();
        assertTrue("El heap debe iniciar vacío", heap.isEmpty());
    }

    @Test
    public void testTamanioAlAgregar() {
        VectorHeap<Paciente> heap = new VectorHeap<>();
        heap.add(new Paciente("Juan Perez", "fractura de pierna", 'C'));
        assertEquals("El tamaño debe ser 1", 1, heap.size());
    }

    @Test
    public void testGetFirstMayorPrioridad() {
        VectorHeap<Paciente> heap = new VectorHeap<>();
        heap.add(new Paciente("Juan Perez", "fractura de pierna", 'C'));
        heap.add(new Paciente("Maria Ramirez", "apendicitis", 'A'));
        heap.add(new Paciente("Lorenzo Toledo", "chikunguya", 'E'));
        assertEquals("El primero debe ser prioridad A", 'A', heap.getFirst().getCodigoEmergencia());
    }

    @Test
    public void testRemoveOrdenCorrecto() {
        VectorHeap<Paciente> heap = new VectorHeap<>();
        heap.add(new Paciente("Juan Perez", "fractura de pierna", 'C'));
        heap.add(new Paciente("Maria Ramirez", "apendicitis", 'A'));
        heap.add(new Paciente("Lorenzo Toledo", "chikunguya", 'E'));
        heap.add(new Paciente("Carmen Sarmientos", "dolores de parto", 'B'));

        assertEquals('A', heap.remove().getCodigoEmergencia());
        assertEquals('B', heap.remove().getCodigoEmergencia());
        assertEquals('C', heap.remove().getCodigoEmergencia());
        assertEquals('E', heap.remove().getCodigoEmergencia());
    }

    @Test
    public void testHeapVacioDepuesDeRetirarTodo() {
        VectorHeap<Paciente> heap = new VectorHeap<>();
        heap.add(new Paciente("Juan Perez", "fractura de pierna", 'C'));
        heap.remove();
        assertTrue("Heap debe estar vacío", heap.isEmpty());
    }
}