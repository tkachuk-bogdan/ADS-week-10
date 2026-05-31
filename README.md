# ADS Week 7 — Sorting and Searching Algorithm Analysis

A performance benchmarking project that implements and analyzes three fundamental algorithms in Java: Selection Sort, Quick Sort, and Binary Search. The goal is to empirically verify their Big-O complexity by measuring execution time across different array sizes and data structures.

## Author

**Bogdan Tkachuk** — Astana IT University, Software Engineering

## Project Structure

ADS WEEK 7/
├── src/
│   ├── Sorter.java       # Selection Sort, Quick Sort, random array generator
│   ├── Searcher.java     # Binary Search
│   ├── Experiment.java   # Benchmark runner (nanoTime measurements)
│   └── Main.java         # Entry point
├── README.md
└── .gitignore

## Algorithms

### Selection Sort (Basic)
A comparison-based algorithm that repeatedly finds the minimum element from the unsorted portion and places it at the beginning.

- **Time Complexity:** O(n²) in all cases (best, average, worst)
- **Space Complexity:** O(1) — in-place
- **Stable:** No

### Quick Sort (Advanced)
A divide-and-conquer algorithm that picks a pivot element and partitions the array around it, then recursively sorts the sub-arrays.

- **Time Complexity:** O(n log n) average, **O(n²) worst case** (on already sorted data with last-element pivot)
- **Space Complexity:** O(log n) — recursion stack
- **Stable:** No

### Binary Search
An efficient search algorithm that halves the search interval each iteration. Requires a sorted array.

- **Time Complexity:** O(log n)
- **Space Complexity:** O(1)

## How It Works
Main
└── Experiment.runAllExperiments()
├── Sorter.generateRandomArray()    → creates test data
├── Experiment.measureSortTime()    → calls Sorter.basicSort / advancedSort
├── Arrays.sort()                   → prepares sorted array
└── Experiment.measureSearchTime()  → calls Searcher.search

For each array size (10, 100, 1000, 5000), the program:
1. Generates a random array
2. Measures Selection Sort and Quick Sort on random data
3. Sorts a copy of the array
4. Measures Binary Search on the sorted copy
5. Re-measures both sorts on the already-sorted array (to catch Quick Sort's worst case)

Timing uses `System.nanoTime()` for nanosecond precision. A `try/catch (StackOverflowError)` block protects against deep recursion in Quick Sort on sorted inputs.

## Experimental Results

Execution times in nanoseconds (local machine, JDK 25):

| Size | Type   | Selection Sort | Quick Sort  | Binary Search |
|------|--------|----------------|-------------|---------------|
| 10   | Random | 6,200          | 7,700       | 2,700         |
| 100  | Random | 133,800        | 35,900      | 1,500         |
| 1000 | Random | 9,168,400      | 389,900     | 1,400         |
| 5000 | Random | 16,078,400     | 330,300     | 2,100         |
| 5000 | Sorted | 5,541,000      | 11,485,100  | ---           |

## Performance Analysis

**Which sorting algorithm performed faster?**
Quick Sort is significantly faster for large random arrays. At 5,000 elements it's ~48× faster than Selection Sort, matching the O(n log n) vs O(n²) theoretical difference.

**How does performance change with input size?**
Selection Sort's execution time grows quadratically as expected. Quick Sort grows linearly-logarithmically, staying efficient even at 5,000 elements.

**How does sorted vs unsorted data affect performance?**
Quick Sort performed **worse** on sorted data (11.4 ms) than on random data (0.3 ms). This is the classic Quick Sort pitfall — the implementation uses the last element as a pivot, which is the worst-case scenario on already sorted input (partition produces empty left side and full right side, degrading to O(n²)).

**Do the results match Big-O theory?**
Yes. Selection Sort showed clear quadratic growth, and Binary Search remained nearly constant regardless of size — confirming O(log n).

**Which searching algorithm is more efficient?**
Binary Search is extremely efficient. Going from 10 to 5,000 elements barely changed search time, because log₂(5000) ≈ 12 operations.

**Why does Binary Search require a sorted array?**
It uses the middle element to decide which half to discard. Without sorting, the comparison is meaningless and the target could be in either half.

## Key Takeaways

- Choosing the right algorithm matters more than hardware power
- Selection Sort is simple but fails at scale (O(n²))
- Quick Sort is fast on average but has worst-case behavior on sorted data — pivot choice matters
- Binary Search demonstrates the power of O(log n): doubling input adds only one operation

## Possible Improvements

- Use median-of-three pivot selection in Quick Sort to avoid worst-case on sorted data
- Add JMH (Java Microbenchmark Harness) for proper benchmarking with JIT warm-up
- Add JUnit tests to verify correctness of sorting output
- Export results to CSV for visualization

## How to Run

```bash
# Compile
javac src/*.java -d out

# Run
java -cp out Main
```

Or open the project in IntelliJ IDEA and run `Main.java`.

## Tech Stack

- Java 25
- IntelliJ IDEA 2025.2.6.1
- 
