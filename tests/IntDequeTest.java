import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.ArrayDeque;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class IntDequeTest {
    private void contents(IntDeque d, int... values) {
        assertArrayEquals(values, d.toArray());
        assertEquals(values.length, d.getSize());
        assertEquals(values.length == 0, d.isEmpty());
        if (values.length > 0) {
            assertEquals(values[0], d.peekFirst());
            assertEquals(values[values.length - 1], d.peekLast());
        }
    }

    @Test void defaultConstructor() {
        IntDeque d = new IntDeque();
        contents(d);
        assertEquals("[]", d.toString());
        d.addLast(7);
        contents(d, 7);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 8})
    void customCapacityAndGrowth(int capacity) {
        IntDeque d = new IntDeque(capacity);
        for (int i = 0; i < 40; i++) d.addLast(i);
        for (int i = 0; i < 40; i++) assertEquals(i, d.removeFirst());
        contents(d);
    }

    @Test void negativeCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new IntDeque(-1));
    }

    @Test void addAndRemoveAtBothEnds() {
        IntDeque d = new IntDeque(2);
        d.addFirst(2);
        d.addFirst(1);
        d.addLast(3);
        contents(d, 1, 2, 3);
        assertEquals(3, d.removeLast());
        assertEquals(1, d.removeFirst());
        assertEquals(2, d.removeLast());
        contents(d);
        d.addFirst(9);
        contents(d, 9);
    }

    @Test void wrapAroundThenResizeFromRear() {
        IntDeque d = new IntDeque(3);
        d.addLast(1); d.addLast(2); d.addLast(3);
        assertEquals(1, d.removeFirst());
        d.addLast(4);
        contents(d, 2, 3, 4);
        d.addLast(5);
        contents(d, 2, 3, 4, 5);
    }

    @Test void wrapAroundThenResizeFromFront() {
        IntDeque d = new IntDeque(3);
        d.addLast(2); d.addLast(3); d.addLast(4);
        d.removeLast();
        d.addFirst(1);
        d.addFirst(0);
        contents(d, 0, 1, 2, 3);
    }

    @Test void peekIsNonDestructiveAndSupportsIntegerLimits() {
        IntDeque d = new IntDeque();
        d.addFirst(Integer.MIN_VALUE);
        d.addLast(Integer.MAX_VALUE);
        for (int i = 0; i < 3; i++) contents(d, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Test void arrayCopyAndLogicalString() {
        IntDeque d = new IntDeque(3);
        d.addLast(1); d.addLast(2); d.addLast(3);
        d.removeFirst(); d.addLast(4);
        d.toArray()[0] = 99;
        assertEquals("[2, 3, 4]", d.toString());
        contents(d, 2, 3, 4);
    }

    @Test void emptyOperationsThrowWithoutMutation() {
        IntDeque d = new IntDeque();
        assertThrows(java.util.NoSuchElementException.class, d::peekFirst);
        assertThrows(java.util.NoSuchElementException.class, d::peekLast);
        assertThrows(java.util.NoSuchElementException.class, d::removeFirst);
        assertThrows(java.util.NoSuchElementException.class, d::removeLast);
        contents(d);
    }

    @Test void randomizedAgainstArrayDeque() {
        Random random = new Random(45);
        IntDeque d = new IntDeque(3);
        ArrayDeque<Integer> ref = new ArrayDeque<>();
        for (int k = 0; k < 5000; k++) {
            int op = random.nextInt(4), v = random.nextInt();
            if (ref.isEmpty() || op == 0) { d.addFirst(v); ref.addFirst(v); }
            else if (op == 1) { d.addLast(v); ref.addLast(v); }
            else if (op == 2) assertEquals(ref.removeFirst().intValue(), d.removeFirst());
            else assertEquals(ref.removeLast().intValue(), d.removeLast());
            contents(d, ref.stream().mapToInt(Integer::intValue).toArray());
        }
    }
}
