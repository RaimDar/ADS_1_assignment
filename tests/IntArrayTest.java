import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class IntArrayTest {
    private void contents(IntArray a, int... expected) {
        assertEquals(expected.length, a.getSize());
        assertTrue(a.getCapacity() >= a.getSize());
        assertEquals(expected.length == 0, a.isEmpty());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], a.get(i));
        }
    }

    @Test void defaultConstructor() {
        IntArray a = new IntArray();
        contents(a);
        assertEquals(1, a.getCapacity());
        assertEquals("[]", a.toString());
    }

    @Test void arrayConstructorCopiesInput() {
        int[] source = {0, -4, 7};
        IntArray a = new IntArray(source);
        source[1] = 99;
        contents(a, 0, -4, 7);
    }

    @Test void emptyArrayConstructorCanGrow() {
        IntArray a = new IntArray(new int[0]);
        a.addLast(5);
        contents(a, 5);
    }

    @Test void copyConstructorIsIndependent() {
        IntArray a = new IntArray(new int[]{1, 2});
        IntArray b = new IntArray(a);
        b.set(0, 9);
        a.addLast(3);
        contents(a, 1, 2, 3);
        contents(b, 9, 2);
    }

    @Test void appendDoublesCapacity() {
        IntArray a = new IntArray();
        for (int i = 0; i < 65; i++) {
            a.addLast(i);
            assertEquals(i + 1, a.getSize());
        }
        assertEquals(128, a.getCapacity());
        for (int i = 0; i < 65; i++) assertEquals(i, a.get(i));
    }

    @Test void addFirstShiftsElements() {
        IntArray a = new IntArray();
        a.addFirst(2);
        a.addFirst(-1);
        a.addFirst(0);
        contents(a, 0, -1, 2);
    }

    @Test void insertAtStartMiddleAndEnd() {
        IntArray a = new IntArray(new int[]{2, 4});
        a.add(0, 1);
        a.add(2, 3);
        a.add(a.getSize(), 5);
        contents(a, 1, 2, 3, 4, 5);
    }

    @Test void getAndSetExtremeIntegers() {
        IntArray a = new IntArray(new int[]{3, 4});
        a.set(0, Integer.MIN_VALUE);
        a.set(1, Integer.MAX_VALUE);
        contents(a, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Test void removesAtBothEndsAndMiddle() {
        IntArray a = new IntArray(new int[]{1, 2, 3, 4});
        assertEquals(2, a.remove(1));
        assertEquals(1, a.removeFirst());
        assertEquals(4, a.removeLast());
        assertEquals(3, a.removeLast());
        contents(a);
        a.addFirst(8);
        contents(a, 8);
    }

    @Test void invalidIndicesDoNotMutateArray() {
        IntArray a = new IntArray(new int[]{4, 5});
        assertThrows(IndexOutOfBoundsException.class, () -> a.add(-1, 9));
        assertThrows(IndexOutOfBoundsException.class, () -> a.add(3, 9));
        assertThrows(IndexOutOfBoundsException.class, () -> a.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> a.get(2));
        assertThrows(IndexOutOfBoundsException.class, () -> a.set(2, 9));
        assertThrows(IndexOutOfBoundsException.class, () -> a.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> a.remove(2));
        contents(a, 4, 5);
    }

    @Test void emptyIndexedOperationsFail() {
        IntArray a = new IntArray();
        assertThrows(IndexOutOfBoundsException.class, a::removeFirst);
        assertThrows(IndexOutOfBoundsException.class, a::removeLast);
        assertThrows(IndexOutOfBoundsException.class, () -> a.get(0));
        contents(a);
    }

    @Test void indexOfReturnsFirstOccurrenceOrMinusOne() {
        IntArray a = new IntArray(new int[]{7, 0, 7});
        assertEquals(0, a.indexOf(7));
        assertEquals(1, a.indexOf(0));
        assertEquals(-1, a.indexOf(99));
        a.remove(1);
        assertEquals(-1, a.indexOf(0));
    }

    @Test void cloneIsIndependent() {
        IntArray a = new IntArray(new int[]{1, 2});
        IntArray b = a.clone();
        assertNotSame(a, b);
        b.reverse();
        contents(a, 1, 2);
        contents(b, 2, 1);
    }

    @Test void reverseOddEvenEmptyAndSingleton() {
        for (int n = 0; n <= 5; n++) {
            IntArray a = new IntArray();
            for (int i = 0; i < n; i++) a.addLast(i);
            a.reverse();
            for (int i = 0; i < n; i++) assertEquals(n - i - 1, a.get(i));
            a.reverse();
            for (int i = 0; i < n; i++) assertEquals(i, a.get(i));
        }
    }

    @Test void duplicateRemovalPreservesFirstOccurrenceOrder() {
        IntArray a = new IntArray(new int[]{3, -1, 3, 0, -1, 2, 0});
        a.removeDuplicates();
        contents(a, 3, -1, 0, 2);
        a.removeDuplicates();
        contents(a, 3, -1, 0, 2);
    }

    @Test void duplicateRemovalEmptyAndAllEqual() {
        IntArray a = new IntArray();
        a.removeDuplicates();
        contents(a);
        a = new IntArray(new int[]{0, 0, 0});
        a.removeDuplicates();
        contents(a, 0);
    }

    @Test void stringUsesLogicalSize() {
        IntArray a = new IntArray(new int[]{1, -2, 3});
        a.removeLast();
        assertEquals("[1, -2]", a.toString());
    }

    @Test void randomizedAgainstArrayList() {
        Random random = new Random(41);
        IntArray a = new IntArray();
        ArrayList<Integer> ref = new ArrayList<>();
        for (int k = 0; k < 2500; k++) {
            int op = random.nextInt(5);
            int value = random.nextInt(101) - 50;
            if (ref.isEmpty() || op == 0) {
                int i = random.nextInt(ref.size() + 1);
                a.add(i, value);
                ref.add(i, value);
            } else if (op == 1) {
                int i = random.nextInt(ref.size());
                assertEquals(ref.remove(i).intValue(), a.remove(i));
            } else if (op == 2) {
                int i = random.nextInt(ref.size());
                a.set(i, value);
                ref.set(i, value);
            } else if (op == 3) {
                a.reverse();
                Collections.reverse(ref);
            } else {
                a.addLast(value);
                ref.add(value);
            }
            contents(a, ref.stream().mapToInt(Integer::intValue).toArray());
        }
    }
}
