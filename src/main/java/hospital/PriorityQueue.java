package hospital;

/**
 * Interfaz PriorityQueue que define las operaciones básicas de una cola con prioridad.
 * @param <E> tipo de elemento que debe ser Comparable
 */
public interface PriorityQueue<E extends Comparable<E>> {

    /**
     * Agrega un elemento a la cola con prioridad.
     * @param value el elemento a agregar
     */
    public void add(E value);

    /**
     * Retorna el elemento con mayor prioridad sin retirarlo.
     * @return el elemento con mayor prioridad
     */
    public E getFirst();

    /**
     * Retira y retorna el elemento con mayor prioridad.
     * @return el elemento con mayor prioridad
     */
    public E remove();

    /**
     * Verifica si la cola está vacía.
     * @return true si está vacía, false en caso contrario
     */
    public boolean isEmpty();

    /**
     * Retorna el tamaño de la cola.
     * @return número de elementos en la cola
     */
    public int size();
}