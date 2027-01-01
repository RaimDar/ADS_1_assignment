public class IntQueueStack implements IntStack {
    private IntQueue q1, q2;
    private int size;
    public IntQueueStack() {
        q1 = new IntListQueue();
        q2 = new IntListQueue();
        size = 0;
    }

    @Override
    public void push(int x) {
        q2.enqueue(x);
        while (!q1.empty()) q2.enqueue(q1.dequeue());
        IntQueue t = q1;
        q1 = q2;
        q2 = t;
        size++;
    }

    @Override
    public int pop() {
        if (empty()) throw new java.util.NoSuchElementException();
        size--;
        return q1.dequeue();
    }

    @Override
    public int peek() {
        if (empty()) throw new java.util.NoSuchElementException();
        return q1.peek();
    }

    @Override
    public boolean empty() {
        return size == 0;
    }

    @Override
    public String toString() {
        return q1.toString();
    }
}
