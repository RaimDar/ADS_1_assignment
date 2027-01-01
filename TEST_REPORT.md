# Assignment 1 — test report

## Results

Test framework: JUnit Jupiter 6.0.1 (JUnit Platform Console Standalone).
Runtime: OpenJDK 21; compilation: Eclipse Java compiler 3.42.0.

| Task | Test class | Passed | Failed |
|---|---|---:|---:|
| 1 | IntArrayTest | 18 | 0 |
| 2 | IntSetTest | 16 | 0 |
| 3 | IntListTest | 14 | 0 |
| 4 | IntDequeTest | 14 | 0 |
| 5 | StackQueueTest | 16 | 0 |
| Total | | 78 | 0 |

Initial run: 75 passed, 3 failed. Final run: 78 passed, 0 failed, 0 skipped.
Parameterized invocations are counted individually. Randomized tests use fixed seeds.

## Changes after review

- Empty IntArrayStack peek/pop and IntListQueue peek now consistently throw NoSuchElementException, like the other stack/queue adapters.
- IntStackQueue.toString() now displays the complete FIFO order, including when elements are split between both stacks, without moving elements.
- IntSet algebra now appends sorted merge results directly, removing repeated binary searches. Union, intersection, difference and symmetric difference take O(n+m) time; result storage is O(n+m) in the worst case.

## Boundary conventions (not explicitly specified in the original task)

- Invalid indexed operations, including IntArray empty removals, throw IndexOutOfBoundsException.
- Empty linked-list/deque/stack/queue endpoint operations and empty set min/max throw NoSuchElementException.
- Negative deque capacity throws IllegalArgumentException; zero capacity is supported by allocating one initial slot.
- IntList.set returns the previous value.
- IntArray and IntDeque strings use square brackets; IntSet uses braces; IntList and list-based adapters use the starter linked-list format. IntStackQueue displays FIFO order in square brackets.
- Null input arrays fail with IllegalArgumentException.

The original public API was reviewed, including constructors and all required methods; the starter demo main methods are not part of the data-structure API. Tests cover resizing, wrap-around, stable duplicate removal, copies, sorted uniqueness, set algebra, invalid indices, linked-list reversal, empty-to-nonempty transitions, non-destructive peeks and both FIFO/LIFO adapter implementations. Standard collections in tests serve only as independent reference implementations.

These are independently written tests, not the instructor's hidden JUnit tests. Passing them does not guarantee the instructor's grading result.

## Reproduce

Use Maven with a JDK 17+ and run `mvn test`. The reported run used the JUnit Console directly.
