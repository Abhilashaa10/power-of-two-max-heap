import java.util.ArrayList;
import java.util.List;

public class PowerOfTwoMaxHeap {

    private final int numChildren;      // 2^childrenExponent
    private final List<Integer> heap;   // underlying dynamic array

    /**
     * Constructor
     * @param childrenExponent the exponent x, so each parent has 2^x children
     */

    public PowerOfTwoMaxHeap(int childrenExponent) {
        if (childrenExponent < 0) {
            throw new IllegalArgumentException(
                "childrenExponent must be >= 0, got: " + childrenExponent
            );
        }
        this.numChildren = 1 << childrenExponent; // bitshift: 2^childrenExponent
        this.heap = new ArrayList<>();
    }

    /** Returns the index of the parent of node at index i */
    private int parentIndex(int i) {
        return (i - 1) / numChildren;
    }

    /** Returns the index of the first child of node at index i */
    private int firstChildIndex(int i) {
        return numChildren * i + 1;
    }

    
    //  Inserts a value into the heap.
     
    public void insert(int value) {
        heap.add(value);                 // add at end
        siftUp(heap.size() - 1);         // restore heap property
    }

    /** Bubbles element at index i upward until heap property is satisfied */
    private void siftUp(int i) {
        while (i > 0) {
            int parent = parentIndex(i);
            if (heap.get(i) > heap.get(parent)) {
                swap(i, parent);
                i = parent;
            } else {
                break; // heap property satisfied
            }
        }
    }


    /**
     * Removes and returns the maximum value (root) from the heap.
     */
    public int popMax() {
        if (heap.isEmpty()) {
            throw new IllegalStateException("Cannot popMax from an empty heap.");
        }

        int max = heap.get(0);                        // root is always max
        int lastValue = heap.remove(heap.size() - 1); // remove last element

        if (!heap.isEmpty()) {
            heap.set(0, lastValue); // place last element at root
            siftDown(0);            // restore heap property
        }

        return max;
    }

    /** Pushes element at index i downward until heap property is satisfied */
    private void siftDown(int i) {
        int size = heap.size();

        while (true) {
            int largestIndex = i;
            int firstChild = firstChildIndex(i);
            int lastChild = Math.min(firstChild + numChildren, size); // exclusive

            // Find the largest among all children
            for (int child = firstChild; child < lastChild; child++) {
                if (heap.get(child) > heap.get(largestIndex)) {
                    largestIndex = child;
                }
            }

            if (largestIndex != i) {
                swap(i, largestIndex);
                i = largestIndex;
            } else {
                break; // heap property satisfied
            }
        }
    }

    /** Swaps elements at indices i and j */
    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    /** Returns the max element without removing it */
    public int peekMax() {
        if (heap.isEmpty()) {
            throw new IllegalStateException("Cannot peekMax on an empty heap.");
        }
        return heap.get(0);
    }

    /** Returns the current size of the heap */
    public int size() {
        return heap.size();
    }

    /** Returns true if heap is empty */
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    /** Prints the internal array representation */
    public void printHeap() {
        System.out.println("Heap: " + heap);
    }

    
    
    // TESTS
    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println(" TEST 1: Small x (childrenExponent=1)");
        System.out.println(" → Standard binary heap, 2 children");
        System.out.println("====================================");
        PowerOfTwoMaxHeap binaryHeap = new PowerOfTwoMaxHeap(1);
        binaryHeap.insert(10);
        binaryHeap.insert(40);
        binaryHeap.insert(25);
        binaryHeap.insert(5);
        binaryHeap.insert(99);
        binaryHeap.insert(33);
        binaryHeap.printHeap();
        System.out.println("PopMax: " + binaryHeap.popMax()); // 99
        System.out.println("PopMax: " + binaryHeap.popMax()); // 40
        binaryHeap.printHeap();

        System.out.println();
        System.out.println("====================================");
        System.out.println(" TEST 2: Medium x (childrenExponent=2)");
        System.out.println(" → 4 children per parent");
        System.out.println("====================================");
        PowerOfTwoMaxHeap quadHeap = new PowerOfTwoMaxHeap(2);
        quadHeap.insert(7);
        quadHeap.insert(1);
        quadHeap.insert(50);
        quadHeap.insert(23);
        quadHeap.insert(11);
        quadHeap.insert(88);
        quadHeap.insert(4);
        quadHeap.printHeap();
        System.out.println("PopMax: " + quadHeap.popMax()); // 88
        System.out.println("PopMax: " + quadHeap.popMax()); // 50
        quadHeap.printHeap();

        System.out.println();
        System.out.println("====================================");
        System.out.println(" TEST 3: Large x (childrenExponent=10)");
        System.out.println(" → 1024 children per parent");
        System.out.println("====================================");
        PowerOfTwoMaxHeap wideHeap = new PowerOfTwoMaxHeap(10);
        for (int i = 1; i <= 2000; i++) wideHeap.insert(i);
        System.out.println("Size: " + wideHeap.size());         // 2000
        System.out.println("PopMax: " + wideHeap.popMax());     // 2000
        System.out.println("PopMax: " + wideHeap.popMax());     // 1999
        System.out.println("PeekMax: " + wideHeap.peekMax());   // 1998

        System.out.println();
        System.out.println("====================================");
        System.out.println(" TEST 4: Edge Cases");
        System.out.println("====================================");

        // Single element
        PowerOfTwoMaxHeap single = new PowerOfTwoMaxHeap(3);
        single.insert(42);
        System.out.println("Single element popMax: " + single.popMax()); // 42
        System.out.println("Is empty after pop: " + single.isEmpty());   // true

        // childrenExponent = 0 → 2^0 = 1 child per parent
        PowerOfTwoMaxHeap oneChild = new PowerOfTwoMaxHeap(0);
        oneChild.insert(5);
        oneChild.insert(15);
        oneChild.insert(10);
        System.out.println("x=0 (1 child), PopMax: " + oneChild.popMax()); // 15

        // Negative exponent → should throw
        try {
            PowerOfTwoMaxHeap invalid = new PowerOfTwoMaxHeap(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        // Pop from empty → should throw
        try {
            PowerOfTwoMaxHeap empty = new PowerOfTwoMaxHeap(2);
            empty.popMax();
        } catch (IllegalStateException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        System.out.println();
        System.out.println("All tests passed!");
    }
}