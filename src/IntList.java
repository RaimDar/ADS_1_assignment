public class IntList {
    int size;
    Node head;
    private Node tail;
    public IntList() {
        size = 0;
        head = null;
        tail = null;
    }

    public IntList(int[] array) {
        this();
        if (array == null) throw new IllegalArgumentException();
        addAll(array);
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(int x) {
        head = new Node(x, head);
        if (size == 0) tail = head;
        size++;
    }

    public void addLast(int x) {
        Node n = new Node(x, null);
        if (tail == null) head = n;
        else tail.next = n;
        tail = n;
        size++;
    }

    private Node at(int i) {
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
        Node n = head;
        for (int j = 0; j < i; j++) n = n.next;
        return n;
    }

    public void add(int i, int x) {
        if (i < 0 || i > size) throw new IndexOutOfBoundsException();
        if (i == 0) {
            addFirst(x);
            return;
        }
        if (i == size) {
            addLast(x);
            return;
        }
        Node p = at(i - 1);
        p.next = new Node(x, p.next);
        size++;
    }

    public int removeFirst() {
        if (isEmpty()) throw new java.util.NoSuchElementException();
        int x = head.x;
        head = head.next;
        if (--size == 0) tail = null;
        return x;
    }

    public int removeLast() {
        if (isEmpty()) throw new java.util.NoSuchElementException();
        if (size == 1) return removeFirst();
        Node p = at(size - 2);
        int x = tail.x;
        p.next = null;
        tail = p;
        size--;
        return x;
    }

    public int remove(int i) {
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
        if (i == 0) return removeFirst();
        if (i == size - 1) return removeLast();
        Node p = at(i - 1);
        int x = p.next.x;
        p.next = p.next.next;
        size--;
        return x;
    }

    public int get(int i) {
        return at(i).x;
    }

    public int set(int i, int x) {
        Node n = at(i);
        int old = n.x;
        n.x = x;
        return old;
    }

    public void reverse() {
        Node prev = null, cur = head;
        tail = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        head = prev;
    }

    public void removeElements(int x) {
        while (head != null && head.x == x) {
            head = head.next;
            size--;
        }
        if (head == null) {
            tail = null;
            return;
        }
        Node p = head;
        while (p.next != null) {
            if (p.next.x == x) {
                p.next = p.next.next;
                size--;
            } else p = p.next;
        }
        tail = p;
    }

    public void addAll(int[] a) {
        if (a == null) throw new IllegalArgumentException();
        for (int x : a) addLast(x);
    }

    public int[] toArray() {
        int[] a = new int[size];
        Node p = head;
        for (int i = 0; i < size; i++) {
            a[i] = p.x;
            p = p.next;
        }
        return a;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("head->");
        Node p = head;
        while (p != null) {
            s.append(p.x).append("->");
            p = p.next;
        }
        return s.append("null").toString();
    }

    class Node {
        int x;
        Node next;
        Node(int x, Node next) {
            this.x = x;
            this.next = next;
        }
    }
}
