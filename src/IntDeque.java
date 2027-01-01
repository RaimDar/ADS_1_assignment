public class IntDeque {
    private int size;
    private int[] array;
    private int front;
    public IntDeque() {
        this(1);
    }

    public IntDeque(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException();
        size = 0;
        array = new int[Math.max(1, capacity)];
        front = 0;
    }

    private void growIfFull() {
        if (size < array.length) return;
        int[] a = new int[array.length * 2];
        for (int i = 0; i < size; i++) a[i] = array[(front + i) % array.length];
        array = a;
        front = 0;
    }

    private void requireNotEmpty() {
        if (size == 0) throw new java.util.NoSuchElementException();
    }

    public void addFirst(int x) {
        growIfFull();
        front = (front - 1 + array.length) % array.length;
        array[front] = x;
        size++;
    }

    public int peekFirst() {
        requireNotEmpty();
        return array[front];
    }

    public int removeFirst() {
        requireNotEmpty();
        int x = array[front];
        array[front] = 0;
        front = (front + 1) % array.length;
        size--;
        if (size == 0) front = 0;
        return x;
    }

    public void addLast(int x) {
        growIfFull();
        array[(front + size) % array.length] = x;
        size++;
    }

    public int peekLast() {
        requireNotEmpty();
        return array[(front + size - 1) % array.length];
    }

    public int removeLast() {
        requireNotEmpty();
        int i = (front + size - 1) % array.length;
        int x = array[i];
        array[i] = 0;
        size--;
        if (size == 0) front = 0;
        return x;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    public int[] toArray() {
        int[] a = new int[size];
        for (int i = 0; i < size; i++) a[i] = array[(front + i) % array.length];
        return a;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) s.append(", ");
            s.append(array[(front + i) % array.length]);
        }
        return s.append("]").toString();
    }
}
