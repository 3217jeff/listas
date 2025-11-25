//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ListaOrdenada<Integer> lista = new ListaOrdenada<>();

        // Insertar elementos en orden aleatorio
        lista.insert(5);
        lista.insert(2);
        lista.insert(9);
        lista.insert(1);
        lista.insert(3);
        lista.insert(5); // duplicado permitido

        System.out.println("Lista después de inserciones: " + lista);
        System.out.println("Tamaño: " + lista.size());

        // Buscar
        System.out.println("Contiene 3? " + lista.contains(3));
        System.out.println("Contiene 7? " + lista.contains(7));

        // Eliminar
        lista.remove(5); // elimina la primera ocurrencia de 5
        System.out.println("Lista después de eliminar 5: " + lista);

        lista.remove(1);
        System.out.println("Lista después de eliminar 1: " + lista);

        // Iterar y mostrar elementos
        System.out.print("Recorrido: ");
        for (Integer v : lista) {
            System.out.print(v + " ");
        }
        System.out.println();
    }
}

// Nodo para la lista enlazada (genérico)
class Nodo<T> {
    T value;
    Nodo<T> next;

    Nodo(T value) {
        this.value = value;
    }
}

// Lista simplemente enlazada ordenada (ascendente). Permite elementos repetidos.
class ListaOrdenada<T extends Comparable<T>> implements Iterable<T> {
    private Nodo<T> head;
    private int size = 0;

    public void insert(T value) {
        Nodo<T> nuevo = new Nodo<>(value);
        if (head == null || head.value.compareTo(value) > 0) {
            nuevo.next = head;
            head = nuevo;
        } else {
            Nodo<T> actual = head;
            while (actual.next != null && actual.next.value.compareTo(value) <= 0) {
                actual = actual.next;
            }
            nuevo.next = actual.next;
            actual.next = nuevo;
        }
        size++;
    }

    // Elimina la primera ocurrencia del valor y devuelve true si se eliminó
    public boolean remove(T value) {
        if (head == null) return false;
        if (head.value.equals(value)) {
            head = head.next;
            size--;
            return true;
        }
        Nodo<T> actual = head;
        while (actual.next != null && !actual.next.value.equals(value)) {
            actual = actual.next;
        }
        if (actual.next == null) return false;
        actual.next = actual.next.next;
        size--;
        return true;
    }

    public boolean contains(T value) {
        Nodo<T> actual = head;
        while (actual != null) {
            if (actual.value.equals(value)) return true;
            actual = actual.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Nodo<T> actual = head;
        while (actual != null) {
            sb.append(actual.value);
            if (actual.next != null) sb.append(", ");
            actual = actual.next;
        }
        sb.append("]");
        return sb.toString();
    }

    // Implementa Iterator para poder usar for-each
    @Override
    public java.util.Iterator<T> iterator() {
        return new java.util.Iterator<T>() {
            private Nodo<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                T val = current.value;
                current = current.next;
                return val;
            }
        };
    }
}