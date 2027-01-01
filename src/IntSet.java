public class IntSet {
    private int size;
    private int[] array;

    public IntSet() {
        size = 0;
        array = new int[1];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private int lowerBound(int x) {
        int l = 0, r = size;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (array[m] < x) l = m + 1;
            else r = m;
        }
        return l;
    }

    private void ensureCapacity() {
        if (size == array.length) {
            int[] larger = new int[array.length * 2];
            for (int i = 0; i < size; i++) {
                larger[i] = array[i];
            }
            array = larger;
        }
    }

    // Merge operations already produce unique elements in ascending order.
    private void appendSorted(int x) {
        ensureCapacity();
        array[size++] = x;
    }

    public void add(int x) {
        int p = lowerBound(x);
        if (p < size && array[p] == x) return;
        ensureCapacity();
        for (int i = size; i > p; i--) array[i] = array[i - 1];
        array[p] = x;
        size++;
    }

    public void remove(int x) {
        int p = lowerBound(x);
        if (p == size || array[p] != x) return;
        for (int i = p; i < size - 1; i++) array[i] = array[i + 1];
        array[--size] = 0;
    }

    public boolean contains(int x) {
        int p = lowerBound(x);
        return p < size && array[p] == x;
    }

    public boolean isSubsetOf(IntSet that) {
        int i = 0, j = 0;
        while (i < size && j < that.size) {
            if (array[i] == that.array[j]) {
                i++;
                j++;
            } else if (array[i] > that.array[j]) j++;
            else return false;
        }
        return i == size;
    }

    public IntSet union(IntSet that) {
        IntSet r = new IntSet();
        int i = 0, j = 0;
        while (i < size || j < that.size) {
            if (j == that.size || (i < size && array[i] < that.array[j])) r.appendSorted(array[i++]);
            else if (i == size || that.array[j] < array[i]) r.appendSorted(that.array[j++]);
            else {
                r.appendSorted(array[i]);
                i++;
                j++;
            }
        }
        return r;
    }

    public IntSet intersection(IntSet that) {
        IntSet r = new IntSet();
        int i = 0, j = 0;
        while (i < size && j < that.size) {
            if (array[i] < that.array[j]) i++;
            else if (array[i] > that.array[j]) j++;
            else {
                r.appendSorted(array[i]);
                i++;
                j++;
            }
        }
        return r;
    }

    public IntSet difference(IntSet that) {
        IntSet r = new IntSet();
        int i = 0, j = 0;
        while (i < size) {
            if (j == that.size || array[i] < that.array[j]) r.appendSorted(array[i++]);
            else if (array[i] > that.array[j]) j++;
            else {
                i++;
                j++;
            }
        }
        return r;
    }

    public IntSet symmetricDifference(IntSet that) {
        IntSet r = new IntSet();
        int i = 0, j = 0;
        while (i < size || j < that.size) {
            if (j == that.size || (i < size && array[i] < that.array[j])) r.appendSorted(array[i++]);
            else if (i == size || that.array[j] < array[i]) r.appendSorted(that.array[j++]);
            else {
                i++;
                j++;
            }
        }
        return r;
    }

    public int min() {
        if (isEmpty()) throw new java.util.NoSuchElementException();
        return array[0];
    }

    public int max() {
        if (isEmpty()) throw new java.util.NoSuchElementException();
        return array[size - 1];
    }

    public int[] toArray() {
        int[] a = new int[size];
        for (int i = 0; i < size; i++) a[i] = array[i];
        return a;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("{");
        for (int i = 0; i < size; i++) {
            if (i > 0) s.append(", ");
            s.append(array[i]);
        }
        return s.append("}").toString();
    }
}

