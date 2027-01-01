# ADS Assignment 1 - Solutions

Completed all five tasks from [AITU ADS Assignment 1](https://github.com/aitu-ads/assignment1).

| Task | Java implementation |
|---|---|
| Problem 1: Dynamic integer array | `src/IntArray.java` |
| Problem 2: Sorted integer set | `src/IntSet.java` |
| Problem 3: Singly linked list | `src/IntList.java` |
| Problem 4: Circular deque | `src/IntDeque.java` |
| Problem 5: Stack and queue variants | `src/IntStack.java`, `src/IntQueue.java`, `src/IntArrayStack.java`, `src/IntListQueue.java`, `src/IntQueueStack.java`, `src/IntStackQueue.java` |

## Run the JUnit 6 tests

Requires a JDK 17 or newer and Maven.

```bash
mvn test
```

In IntelliJ IDEA, open the repository's `pom.xml` as a Maven project, set the Project SDK to JDK 17 or later, then run the tests under `tests/`.

You can also run the original lightweight check without Maven:

```bash
javac -d out src/*.java tests/QuickTest.java
java -cp out QuickTest
```

## Implementation notes

- Public API signatures match the supplied Java classes. No Java Collections, Stream API or library binary search are used in `src/`. Reference collections are used only in tests.
- Dynamic array and circular deque double their capacity when full.
- Set membership uses binary search; set algebra uses linear two-pointer merges.
- The singly linked list maintains a tail reference for constant-time append.
- The two-stack queue transfers elements only when its output stack is empty.

The task does not specify exceptions for invalid operations or the exact output of the adapter classes' `toString()`. The chosen behavior is documented in [TEST_REPORT.md](TEST_REPORT.md). Instructor-provided JUnit tests are not available.

