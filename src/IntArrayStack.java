public class IntArrayStack implements IntStack {
    private IntArray stack;

    public IntArrayStack() {
        stack = new IntArray();
    }

    @Override
    public void push(int x) {
        stack.addLast(x);
    }

    @Override
    public int pop() {
        if (empty()) {
            throw new java.util.NoSuchElementException();
        }
        return stack.removeLast();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new java.util.NoSuchElementException();
        }
        return stack.get(stack.getSize() - 1);
    }

    @Override
    public boolean empty() {
        return stack.isEmpty();
    }

    // Internal snapshot in bottom-to-top order, without changing the stack.
    int[] snapshot() {
        int[] result = new int[stack.getSize()];
        for (int i = 0; i < result.length; i++) {
            result[i] = stack.get(i);
        }
        return result;
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}

