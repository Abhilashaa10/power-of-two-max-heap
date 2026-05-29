# Power of Two Max Heap

A custom heap implementation in Java where each parent node has **2^x children**, making it a generalized k-ary max heap.

---

##  Features

- Configurable branching factor using exponent `x`
- Max Heap property maintained
- Efficient insert operation
- Efficient popMax operation
- Handles edge cases safely
- Fully tested with multiple scenarios

---

##  How it works

Each node has:

k = 2^x children

Where:
- x = constructor parameter
- k = branching factor

Example:
- x = 1 → 2 children (binary heap)
- x = 2 → 4 children
- x = 3 → 8 children

---

## Operations

### Insert
- Time: O(log_k n)
- Uses sift-up

### popMax
- Time: O(k log_k n)
- Uses sift-down

---

##  Tests Included

- Small heap (binary heap)
- Medium heap (4 children)
- Large heap (1024 children)
- Edge cases:
  - empty heap
  - single element
  - invalid exponent

---

##  Run

```bash
javac src/PowerOfTwoMaxHeap.java
java PowerOfTwoMaxHeap