public class IntArray {
    private int size;
    private int[] data;
    public IntArray() {
        size = 0;
        data = new int[1];
    }

    public IntArray(int[] array) {
        if (array == null) throw new IllegalArgumentException();
        size = array.length;
        data = new int[Math.max(1, size)];
        for (int i = 0; i < size; i++) data[i] = array[i];
    }

    public IntArray(IntArray array) {
        if (array == null) throw new IllegalArgumentException();
        size = array.size;
        data = new int[Math.max(1, array.data.length)];
        for (int i = 0; i < size; i++) data[i] = array.data[i];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return data.length;
    }

    private void ensureCapacity() {
        if (size < data.length) return;
        int[] a = new int[data.length * 2];
        for (int i = 0; i < size; i++) a[i] = data[i];
        data = a;
    }

    private void check(int i) {
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
    }

    public void addLast(int x) {
        ensureCapacity();
        data[size++] = x;
    }

    public void addFirst(int x) {
        add(0, x);
    }

    public void add(int i, int x) {
        if (i < 0 || i > size) throw new IndexOutOfBoundsException();
        ensureCapacity();
        for (int j = size; j > i; j--) data[j] = data[j - 1];
        data[i] = x;
        size++;
    }

    public int get(int i) {
        check(i);
        return data[i];
    }

    public void set(int i, int x) {
        check(i);
        data[i] = x;
    }

    public int removeFirst() {
        return remove(0);
    }

    public int removeLast() {
        return remove(size - 1);
    }

    public int remove(int i) {
        check(i);
        int v = data[i];
        for (int j = i; j < size - 1; j++) data[j] = data[j + 1];
        data[--size] = 0;
        return v;
    }

    public int indexOf(int x) {
        for (int i = 0; i < size; i++) if (data[i] == x) return i;
        return -1;
    }

    @Override
    public IntArray clone() {
        return new IntArray(this);
    }

    public void reverse() {
        for (int i = 0, j = size - 1; i < j; i++, j--) {
            int t = data[i];
            data[i] = data[j];
            data[j] = t;
        }
    }

    public void removeDuplicates() {
        int write = 0;
        for (int read = 0; read < size; read++) {
            boolean seen = false;
            for (int j = 0; j < write; j++) if (data[j] == data[read]) {
                seen = true;
                break;
            }
            if (!seen) data[write++] = data[read];
        }
        for (int j = write; j < size; j++) data[j] = 0;
        size = write;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) s.append(", ");
            s.append(data[i]);
        }
        return s.append("]").toString();
    }
}
