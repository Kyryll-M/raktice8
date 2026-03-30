public class CustomVector {
    private Object[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROWTH_FACTOR = 2;
    private static final int MAX_CAPACITY = 100;

    public CustomVector() throws InvalidCapacityException {
        this(DEFAULT_CAPACITY);
    }

    public CustomVector(int initialCapacity) throws InvalidCapacityException {
        if (initialCapacity < 0) {
            throw new InvalidCapacityException(
                    "Початкова ємність не може бути від'ємною. Передано: " + initialCapacity
            );
        }
        if (initialCapacity > MAX_CAPACITY) {
            throw new InvalidCapacityException(
                    "Початкова ємність не може перевищувати " + MAX_CAPACITY + ". Передано: " + initialCapacity
            );
        }
        this.elements = new Object[initialCapacity];
        this.size = 0;
    }

    public void add(Object element) throws VectorFullException {
        ensureCapacity(size + 1);
        elements[size] = element;
        size++;
    }

    public void add(int index, Object element) throws VectorFullException {
        if (index < 0 || index > size) {
            throw new VectorIndexOutOfBoundsException(
                    "Індекс: " + index + ", Розмір: " + size + ". Неможливо вставити елемент."
            );
        }
        ensureCapacity(size + 1);
        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        elements[index] = element;
        size++;
    }

    public void addFirst(Object element) throws VectorFullException {
        add(0, element);
    }

    public Object get(int index) {
        checkIndex(index);
        return elements[index];
    }

    public Object getFirst() {
        if (isEmpty()) {
            throw new VectorEmptyException("Неможливо отримати перший елемент. Вектор порожній.");
        }
        return get(0);
    }

    public Object getLast() {
        if (isEmpty()) {
            throw new VectorEmptyException("Неможливо отримати останній елемент. Вектор порожній.");
        }
        return get(size - 1);
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    public Object remove(int index) {
        checkIndex(index);
        Object removedElement = elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[size - 1] = null;
        size--;
        return removedElement;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int indexOf(Object element) throws ElementNotFoundException {
        if (element == null) {
            for (int i = 0; i < size; i++) {
                if (elements[i] == null) return i;
            }
        } else {
            for (int i = 0; i < size; i++) {
                if (element.equals(elements[i])) return i;
            }
        }
        throw new ElementNotFoundException("Елемент \"" + element + "\" не знайдено у векторі.");
    }

    public boolean contains(Object element) {
        try {
            indexOf(element);
            return true;
        } catch (ElementNotFoundException e) {
            return false;
        }
    }

    public Object set(int index, Object element) {
        checkIndex(index);
        Object oldElement = elements[index];
        elements[index] = element;
        return oldElement;
    }

    public Object[] toArray() {
        Object[] result = new Object[size];
        for (int i = 0; i < size; i++) {
            result[i] = elements[i];
        }
        return result;
    }

    @Override
    public String toString() {
        if (size == 0) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new VectorIndexOutOfBoundsException(
                    "Індекс: " + index + ", Розмір: " + size + ". Спроба доступу за некоректним індексом."
            );
        }
    }

    private void ensureCapacity(int minCapacity) throws VectorFullException {
        if (minCapacity > MAX_CAPACITY) {
            throw new VectorFullException(
                    "Неможливо збільшити ємність. Максимальна ємність: " + MAX_CAPACITY +
                            ". Запитано: " + minCapacity
            );
        }
        if (minCapacity > elements.length) {
            grow(minCapacity);
        }
    }

    private void grow(int minCapacity) {
        int newCapacity = elements.length * GROWTH_FACTOR;
        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }
        if (newCapacity > MAX_CAPACITY) {
            newCapacity = MAX_CAPACITY;
        }
        Object[] newElements = new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[i];
        }
        elements = newElements;
    }
}