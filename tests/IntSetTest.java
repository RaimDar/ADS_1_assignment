import org.junit.jupiter.api.Test;
import java.util.Random;
import java.util.TreeSet;
import static org.junit.jupiter.api.Assertions.*;

class IntSetTest {
    private IntSet set(int... values) {
        IntSet s = new IntSet();
        for (int value : values) s.add(value);
        return s;
    }

    @Test void emptyConstructor() {
        IntSet s = new IntSet();
        assertTrue(s.isEmpty());
        assertEquals(0, s.getSize());
        assertArrayEquals(new int[0], s.toArray());
        assertEquals("{}", s.toString());
        assertFalse(s.contains(0));
    }

    @Test void addMaintainsSortedUniqueOrder() {
        IntSet s = set(5, -3, 0, 5, 1, -3);
        assertArrayEquals(new int[]{-3, 0, 1, 5}, s.toArray());
        assertEquals(4, s.getSize());
        assertFalse(s.isEmpty());
    }

    @Test void removeExistingAndMissingValues() {
        IntSet s = set(0, 1, 2, 3);
        s.remove(0);
        s.remove(2);
        s.remove(3);
        s.remove(99);
        assertArrayEquals(new int[]{1}, s.toArray());
        s.remove(1);
        assertTrue(s.isEmpty());
        s.remove(1);
        s.add(-1);
        assertTrue(s.contains(-1));
    }

    @Test void containsIncludingIntegerLimits() {
        IntSet s = set(Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        assertTrue(s.contains(Integer.MIN_VALUE));
        assertTrue(s.contains(Integer.MAX_VALUE));
        assertTrue(s.contains(0));
        assertFalse(s.contains(-1));
    }

    @Test void subsetIncludingEmptyAndEqualSets() {
        IntSet a = set(1, 2), b = set(0, 1, 2, 3);
        assertTrue(a.isSubsetOf(b));
        assertFalse(b.isSubsetOf(a));
        assertTrue(a.isSubsetOf(a));
        assertTrue(set().isSubsetOf(a));
        assertFalse(a.isSubsetOf(set()));
        assertTrue(set().isSubsetOf(set()));
    }

    @Test void union() {
        assertArrayEquals(new int[]{1, 3, 4, 5, 7, 8, 9},
                set(1, 3, 5, 7, 9).union(set(3, 4, 5, 8, 9)).toArray());
    }

    @Test void intersection() {
        assertArrayEquals(new int[]{3, 5, 9},
                set(1, 3, 5, 7, 9).intersection(set(3, 4, 5, 8, 9)).toArray());
    }

    @Test void differenceIsDirectional() {
        IntSet a = set(1, 3, 5), b = set(3, 4);
        assertArrayEquals(new int[]{1, 5}, a.difference(b).toArray());
        assertArrayEquals(new int[]{4}, b.difference(a).toArray());
    }

    @Test void symmetricDifference() {
        assertArrayEquals(new int[]{1, 4, 7, 8},
                set(1, 3, 5, 7, 9).symmetricDifference(set(3, 4, 5, 8, 9)).toArray());
    }

    @Test void operationsWithEmptyEqualAndDisjointSets() {
        IntSet a = set(1, 2), b = set();
        assertArrayEquals(a.toArray(), a.union(b).toArray());
        assertArrayEquals(a.toArray(), b.union(a).toArray());
        assertTrue(a.intersection(b).isEmpty());
        assertTrue(b.difference(a).isEmpty());
        assertArrayEquals(a.toArray(), a.difference(b).toArray());
        assertTrue(a.difference(a).isEmpty());
        assertTrue(a.symmetricDifference(a).isEmpty());
        assertArrayEquals(a.toArray(), a.intersection(a).toArray());
        assertArrayEquals(a.toArray(), a.union(a).toArray());
        assertArrayEquals(a.toArray(), b.symmetricDifference(a).toArray());
        assertTrue(a.intersection(set(3, 4)).isEmpty());
    }

    @Test void operationsReturnIndependentResults() {
        IntSet a = set(1, 2), b = set(2, 3);
        for (IntSet result : new IntSet[]{a.union(b), a.intersection(b),
                a.difference(b), a.symmetricDifference(b)}) {
            result.add(99);
            result.remove(2);
            assertArrayEquals(new int[]{1, 2}, a.toArray());
            assertArrayEquals(new int[]{2, 3}, b.toArray());
        }
    }

    @Test void minMaxAndString() {
        IntSet s = set(Integer.MAX_VALUE, 0, Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, s.min());
        assertEquals(Integer.MAX_VALUE, s.max());
        assertEquals("{-2147483648, 0, 2147483647}", s.toString());
        assertEquals(5, set(5).min());
        assertEquals(5, set(5).max());
    }

    @Test void emptyExtremaThrow() {
        IntSet s = set();
        assertThrows(java.util.NoSuchElementException.class, s::min);
        assertThrows(java.util.NoSuchElementException.class, s::max);
    }

    @Test void toArrayReturnsCopy() {
        IntSet s = set(2, 4);
        s.toArray()[0] = 100;
        assertArrayEquals(new int[]{2, 4}, s.toArray());
    }

    @Test void randomizedAgainstTreeSet() {
        Random random = new Random(42);
        IntSet s = set();
        TreeSet<Integer> ref = new TreeSet<>();
        for (int k = 0; k < 3000; k++) {
            int x = random.nextInt(300) - 150;
            if (random.nextBoolean()) { s.add(x); ref.add(x); }
            else { s.remove(x); ref.remove(x); }
            assertEquals(ref.contains(x), s.contains(x));
            assertEquals(ref.size(), s.getSize());
            assertArrayEquals(ref.stream().mapToInt(Integer::intValue).toArray(), s.toArray());
        }
    }

    @Test void randomizedSetAlgebra() {
        Random random = new Random(43);
        for (int k = 0; k < 200; k++) {
            IntSet a = set(), b = set();
            TreeSet<Integer> x = new TreeSet<>(), y = new TreeSet<>();
            for (int i = 0; i < 50; i++) {
                int v = random.nextInt(80) - 40;
                if (random.nextBoolean()) { a.add(v); x.add(v); }
                else { b.add(v); y.add(v); }
            }
            TreeSet<Integer> union = new TreeSet<>(x); union.addAll(y);
            TreeSet<Integer> intersection = new TreeSet<>(x); intersection.retainAll(y);
            TreeSet<Integer> difference = new TreeSet<>(x); difference.removeAll(y);
            TreeSet<Integer> symmetric = new TreeSet<>(union); symmetric.removeAll(intersection);
            assertArrayEquals(union.stream().mapToInt(Integer::intValue).toArray(), a.union(b).toArray());
            assertArrayEquals(intersection.stream().mapToInt(Integer::intValue).toArray(), a.intersection(b).toArray());
            assertArrayEquals(difference.stream().mapToInt(Integer::intValue).toArray(), a.difference(b).toArray());
            assertArrayEquals(symmetric.stream().mapToInt(Integer::intValue).toArray(), a.symmetricDifference(b).toArray());
            assertEquals(y.containsAll(x), a.isSubsetOf(b));
        }
    }
}
