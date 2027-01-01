import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class IntListTest {
    private void contents(IntList l, int... values) {
        assertArrayEquals(values, l.toArray());
        assertEquals(values.length, l.getSize());
        assertEquals(values.length == 0, l.isEmpty());
    }

    @Test void emptyConstructor() {
        IntList l = new IntList();
        contents(l);
        assertEquals("head->null", l.toString());
    }

    @Test void arrayConstructorAndCopy() {
        int[] a = {0, -1, 2};
        IntList l = new IntList(a);
        a[0] = 8;
        contents(l, 0, -1, 2);
        contents(new IntList(new int[0]));
    }

    @Test void insertAtBothEnds() {
        IntList l = new IntList();
        l.addFirst(2);
        l.addLast(3);
        l.addFirst(1);
        contents(l, 1, 2, 3);
        assertEquals("head->1->2->3->null", l.toString());
    }

    @Test void indexedInsertAtAllPositions() {
        IntList l = new IntList();
        l.add(0, 2);
        l.add(0, 1);
        l.add(1, 9);
        l.add(3, 4);
        contents(l, 1, 9, 2, 4);
    }

    @Test void indexedGetSetReturnsOldValue() {
        IntList l = new IntList(new int[]{1, 2, 3});
        assertEquals(2, l.set(1, Integer.MIN_VALUE));
        assertEquals(Integer.MIN_VALUE, l.get(1));
        contents(l, 1, Integer.MIN_VALUE, 3);
    }

    @Test void removeFirstAndLastIncludingSingleton() {
        IntList l = new IntList(new int[]{1, 2, 3});
        assertEquals(1, l.removeFirst());
        assertEquals(3, l.removeLast());
        assertEquals(2, l.removeLast());
        contents(l);
        l.addLast(4);
        assertEquals(4, l.removeFirst());
        contents(l);
    }

    @Test void indexedRemoveAtAllPositions() {
        IntList l = new IntList(new int[]{1, 2, 3, 4});
        assertEquals(2, l.remove(1));
        assertEquals(4, l.remove(2));
        assertEquals(1, l.remove(0));
        assertEquals(3, l.remove(0));
        contents(l);
    }

    @Test void reverseThenAppendKeepsTailCorrect() {
        IntList l = new IntList(new int[]{1, 2, 3});
        l.reverse();
        contents(l, 3, 2, 1);
        l.addLast(4);
        contents(l, 3, 2, 1, 4);
        l.reverse();
        contents(l, 4, 1, 2, 3);
    }

    @Test void reverseEmptyAndSingleton() {
        IntList l = new IntList();
        l.reverse();
        contents(l);
        l.addFirst(1);
        l.reverse();
        contents(l, 1);
        l.addLast(2);
        contents(l, 1, 2);
    }

    @Test void removeElementsAtHeadMiddleTailAndAdjacent() {
        IntList l = new IntList(new int[]{5, 5, 1, 5, 5, 2, 5});
        l.removeElements(5);
        contents(l, 1, 2);
        l.removeElements(99);
        l.addLast(3);
        contents(l, 1, 2, 3);
    }

    @Test void removeAllElementsAndReuse() {
        IntList l = new IntList(new int[]{5, 5, 5});
        l.removeElements(5);
        contents(l);
        l.removeElements(5);
        l.addLast(9);
        contents(l, 9);
    }

    @Test void addAllAndArrayIndependence() {
        IntList l = new IntList(new int[]{1});
        l.addAll(new int[0]);
        l.addAll(new int[]{2, 3});
        l.toArray()[0] = 99;
        contents(l, 1, 2, 3);
    }

    @Test void invalidIndicesAndEmptyOperations() {
        IntList l = new IntList();
        assertThrows(java.util.NoSuchElementException.class, l::removeFirst);
        assertThrows(java.util.NoSuchElementException.class, l::removeLast);
        assertThrows(IndexOutOfBoundsException.class, () -> l.get(0));
        l.addFirst(5);
        assertThrows(IndexOutOfBoundsException.class, () -> l.set(1, 9));
        assertThrows(IndexOutOfBoundsException.class, () -> l.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> l.remove(1));
        assertThrows(IndexOutOfBoundsException.class, () -> l.add(-1, 9));
        assertThrows(IndexOutOfBoundsException.class, () -> l.add(2, 9));
        contents(l, 5);
    }

    @Test void randomizedAgainstArrayList() {
        Random random = new Random(44);
        IntList l = new IntList();
        ArrayList<Integer> ref = new ArrayList<>();
        for (int k = 0; k < 3000; k++) {
            int op = random.nextInt(6), v = random.nextInt(10);
            if (ref.isEmpty() || op == 0) {
                int i = random.nextInt(ref.size() + 1);
                l.add(i, v); ref.add(i, v);
            } else if (op == 1) {
                int i = random.nextInt(ref.size());
                assertEquals(ref.remove(i).intValue(), l.remove(i));
            } else if (op == 2) {
                int i = random.nextInt(ref.size());
                assertEquals(ref.set(i, v).intValue(), l.set(i, v));
            } else if (op == 3) {
                l.reverse(); Collections.reverse(ref);
            } else if (op == 4) {
                l.removeElements(v); ref.removeIf(x -> x == v);
            } else {
                l.addLast(v); ref.add(v);
            }
            contents(l, ref.stream().mapToInt(Integer::intValue).toArray());
        }
    }
}
