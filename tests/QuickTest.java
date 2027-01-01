public class QuickTest {
    private static void check(boolean b) {
        if (!b) throw new AssertionError();
    }

    public static void main(String[] args) {
        IntArray a = new IntArray(new int[] {1, 2, 1, 3});
        a.removeDuplicates();
        check(a.toString().equals("[1, 2, 3]"));
        IntSet s = new IntSet();
        s.add(5);
        s.add(2);
        s.add(5);
        check(s.toString().equals("{2, 5}"));
        IntList l = new IntList(new int[] {1, 2, 3});
        l.reverse();
        check(l.get(0) == 3 && l.get(2) == 1);
        IntDeque d = new IntDeque(1);
        d.addFirst(2);
        d.addLast(3);
        check(d.removeFirst() == 2 && d.removeLast() == 3);
        IntStack st = new IntQueueStack();
        st.push(1);
        st.push(2);
        check(st.pop() == 2 && st.pop() == 1);
        IntQueue q = new IntStackQueue();
        q.enqueue(1);
        q.enqueue(2);
        check(q.dequeue() == 1 && q.dequeue() == 2);
        System.out.println("PASS");
    }
}
