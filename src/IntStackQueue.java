public class IntStackQueue implements IntQueue {
    private IntArrayStack s1, s2;

    public IntStackQueue() {
        s1 = new IntArrayStack();
        s2 = new IntArrayStack();
    }

    @Override
    public void enqueue(int x) {
        s1.push(x);
    }

    private void prepareOutput() {
        if (s2.empty()) {
            while (!s1.empty()) {
                s2.push(s1.pop());
            }
        }
    }

    @Override
    public int dequeue() {
        prepareOutput();
        if (s2.empty()) throw new java.util.NoSuchElementException();
        return s2.pop();
    }

    @Override
    public int peek() {
        prepareOutput();
        if (s2.empty()) throw new java.util.NoSuchElementException();
        return s2.peek();
    }

    @Override
    public boolean empty() {
        return s1.empty() && s2.empty();
    }

    @Override
    public String toString() {
        // Oldest elements are on the output stack, from its top down.
        int[] input = s1.snapshot();
        int[] output = s2.snapshot();
        StringBuilder result = new StringBuilder("[");
        for (int i = output.length - 1; i >= 0; i--) {
            if (result.length() > 1) {
                result.append(", ");
            }
            result.append(output[i]);
        }
        for (int value : input) {
            if (result.length() > 1) {
                result.append(", ");
            }
            result.append(value);
        }
        return result.append("]").toString();
    }
}

