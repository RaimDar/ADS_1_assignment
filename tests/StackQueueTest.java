import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class StackQueueTest {
    private IntStack stack(boolean usingQueues) {
        return usingQueues ? new IntQueueStack() : new IntArrayStack();
    }

    private IntQueue queue(boolean usingStacks) {
        return usingStacks ? new IntStackQueue() : new IntListQueue();
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void stackLifoAndNonDestructivePeek(boolean usingQueues) {
        IntStack s = stack(usingQueues);
        assertTrue(s.empty());
        s.push(0); s.push(-1); s.push(Integer.MAX_VALUE);
        assertFalse(s.empty());
        assertEquals(Integer.MAX_VALUE, s.peek());
        assertEquals(Integer.MAX_VALUE, s.peek());
        assertEquals(Integer.MAX_VALUE, s.pop());
        s.push(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, s.pop());
        assertEquals(-1, s.pop());
        assertEquals(0, s.pop());
        assertTrue(s.empty());
        s.push(9);
        assertEquals(9, s.pop());
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void stackEmptyOperations(boolean usingQueues) {
        IntStack s = stack(usingQueues);
        assertThrows(NoSuchElementException.class, s::peek);
        assertThrows(NoSuchElementException.class, s::pop);
        assertTrue(s.empty());
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void queueFifoWithInterleavedOperations(boolean usingStacks) {
        IntQueue q = queue(usingStacks);
        assertTrue(q.empty());
        q.enqueue(0); q.enqueue(-1); q.enqueue(Integer.MAX_VALUE);
        assertFalse(q.empty());
        assertEquals(0, q.peek());
        assertEquals(0, q.peek());
        assertEquals(0, q.dequeue());
        q.enqueue(Integer.MIN_VALUE);
        assertEquals(-1, q.dequeue());
        assertEquals(Integer.MAX_VALUE, q.dequeue());
        assertEquals(Integer.MIN_VALUE, q.dequeue());
        assertTrue(q.empty());
        q.enqueue(9);
        assertEquals(9, q.dequeue());
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void queueEmptyOperations(boolean usingStacks) {
        IntQueue q = queue(usingStacks);
        assertThrows(NoSuchElementException.class, q::peek);
        assertThrows(NoSuchElementException.class, q::dequeue);
        assertTrue(q.empty());
    }

    @Test void arrayStackString() {
        IntStack s = new IntArrayStack();
        assertEquals("[]", s.toString());
        s.push(1); s.push(2);
        assertEquals("[1, 2]", s.toString());
    }

    @Test void queueStackString() {
        IntStack s = new IntQueueStack();
        assertEquals("head->null", s.toString());
        s.push(1); s.push(2);
        assertEquals("head->2->1->null", s.toString());
    }

    @Test void listQueueString() {
        IntQueue q = new IntListQueue();
        assertEquals("head->null", q.toString());
        q.enqueue(1); q.enqueue(2);
        assertEquals("head->1->2->null", q.toString());
    }

    @Test void stackQueueStringShowsFullLogicalQueue() {
        IntQueue q = new IntStackQueue();
        assertEquals("[]", q.toString());
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        assertEquals("[1, 2, 3]", q.toString());
        assertEquals(1, q.dequeue());
        q.enqueue(4);
        assertEquals("[2, 3, 4]", q.toString());
        assertEquals(2, q.dequeue());
        assertEquals(3, q.dequeue());
        assertEquals(4, q.dequeue());
        assertEquals("[]", q.toString());
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void randomizedStackAgainstArrayDeque(boolean usingQueues) {
        Random r = new Random(46);
        IntStack s = stack(usingQueues);
        ArrayDeque<Integer> ref = new ArrayDeque<>();
        for (int i = 0; i < 1500; i++) {
            if (ref.isEmpty() || r.nextBoolean()) {
                int v = r.nextInt(); s.push(v); ref.push(v);
            } else assertEquals(ref.pop().intValue(), s.pop());
            assertEquals(ref.isEmpty(), s.empty());
            if (!ref.isEmpty()) assertEquals(ref.peek().intValue(), s.peek());
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void randomizedQueueAgainstArrayDeque(boolean usingStacks) {
        Random r = new Random(47);
        IntQueue q = queue(usingStacks);
        ArrayDeque<Integer> ref = new ArrayDeque<>();
        for (int i = 0; i < 3000; i++) {
            if (ref.isEmpty() || r.nextBoolean()) {
                int v = r.nextInt(); q.enqueue(v); ref.addLast(v);
            } else assertEquals(ref.removeFirst().intValue(), q.dequeue());
            assertEquals(ref.isEmpty(), q.empty());
            if (!ref.isEmpty()) assertEquals(ref.peekFirst().intValue(), q.peek());
        }
    }
}
