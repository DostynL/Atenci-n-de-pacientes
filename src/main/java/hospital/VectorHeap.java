package hospital;

import java.util.Vector;

/**
 * Implementación de una cola con prioridad usando un Min-Heap basado en Vector.
 * El elemento con menor valor comparativo tiene mayor prioridad (A antes que B, etc).
 *
 * @param <E> tipo de elemento, debe implementar Comparable
 */
public class VectorHeap<E extends Comparable<E>> implements PriorityQueue<E> {

    /** Vector interno que almacena el heap */
    protected Vector<E> data;

    /**
     * Constructor. Inicializa el heap vacío.
     */
    public VectorHeap() {
        data = new Vector<E>();
    }

    /**
     * Retorna el índice del padre de un nodo.
     * @param i índice del nodo hijo
     * @return índice del padre
     */
    protected static int parent(int i) {
        return (i - 1) / 2;
    }

    /**
     * Retorna el índice del hijo izquierdo de un nodo.
     * @param i índice del nodo padre
     * @return índice del hijo izquierdo
     */
    protected static int left(int i) {
        return 2 * i + 1;
    }

    /**
     * Retorna el índice del hijo derecho de un nodo.
     * @param i índice del nodo padre
     * @return índice del hijo derecho
     */
    protected static int right(int i) {
        return 2 * i + 2;
    }

    /**
     * Mueve el elemento en la posición i hacia arriba hasta restaurar la propiedad del heap.
     * @param i índice del elemento a subir
     */
    protected void percolateUp(int i) {
        E val = data.get(i);
        while (i > 0 && val.compareTo(data.get(parent(i))) < 0) {
            data.set(i, data.get(parent(i)));
            i = parent(i);
        }
        data.set(i, val);
    }

    /**
     * Mueve el elemento en la posición i hacia abajo hasta restaurar la propiedad del heap.
     * @param i índice del elemento a bajar
     */
    protected void pushDown(int i) {
        int n = data.size();
        while (left(i) < n) {
            int smallest = left(i);
            if (right(i) < n && data.get(right(i)).compareTo(data.get(smallest)) < 0) {
                smallest = right(i);
            }
            if (data.get(i).compareTo(data.get(smallest)) <= 0) break;
            E temp = data.get(i);
            data.set(i, data.get(smallest));
            data.set(smallest, temp);
            i = smallest;
        }
    }

    /**
     * Agrega un elemento al heap manteniendo la propiedad de min-heap.
     * @param value el elemento a agregar
     */
    @Override
    public void add(E value) {
        data.add(value);
        percolateUp(data.size() - 1);
    }

    /**
     * Retorna el elemento con mayor prioridad (mínimo) sin retirarlo.
     * @return el elemento en la raíz del heap
     */
    @Override
    public E getFirst() {
        if (isEmpty()) return null;
        return data.get(0);
    }

    /**
     * Retira y retorna el elemento con mayor prioridad (mínimo).
     * @return el elemento retirado
     */
    @Override
    public E remove() {
        if (isEmpty()) return null;
        E minVal = data.get(0);
        E last = data.remove(data.size() - 1);
        if (!data.isEmpty()) {
            data.set(0, last);
            pushDown(0);
        }
        return minVal;
    }

    /**
     * Verifica si el heap está vacío.
     * @return true si no hay elementos
     */
    @Override
    public boolean isEmpty() {
        return data.isEmpty();
    }

    /**
     * Retorna la cantidad de elementos en el heap.
     * @return tamaño del heap
     */
    @Override
    public int size() {
        return data.size();
    }
}