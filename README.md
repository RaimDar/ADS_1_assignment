# ADS Assignment 1 — Solutions

Completed all five tasks from [AITU ADS Assignment 1](https://github.com/aitu-ads/assignment1).

| Task | Java implementation |
|---|---|
| Problem 1: Dynamic integer array | `src/IntArray.java` |
| Problem 2: Sorted integer set | `src/IntSet.java` |
| Problem 3: Singly linked list | `src/IntList.java` |
| Problem 4: Circular deque | `src/IntDeque.java` |
| Problem 5: Stack and queue variants | `src/IntStack.java`, `src/IntQueue.java`, `src/IntArrayStack.java`, `src/IntListQueue.java`, `src/IntQueueStack.java`, `src/IntStackQueue.java` |

All public method signatures are preserved. No Java Collections or Stream API in `src/`.

## Compile

```bash
javac -d out src/*.java
```

A full local smoke-test suite passed 2,448,251 checks, including randomized dynamic array/deque operations. Downloadable project archive includes the test source. The instructor's private JUnit 6 tests were not supplied.
