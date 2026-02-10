# Athletic Race Results (JavaBasics_Task_98_V0.1)

## 📖 Description
This project automates the organization of athletic competition results. It takes raw timing data from participants and sorts them from the fastest (lowest number) to the slowest (highest number) using Java's standard utility methods, ensuring official results are presented in a clear, ascending sequence.

## 📋 Requirements Compliance
**Sort an array of race times and output the result in a specific string format.**

**Requirements:**
- Create an `int[] raceTimes` array with elements 7, 2, 9, 4, and 1.
- Sort the `raceTimes` array in ascending order using `Arrays.sort`.
- Use `Arrays.toString` to format and display the sorted array on the screen.
- Expected output: `[1, 2, 4, 7, 9]`.

## 🚀 Architectural Stack
- **Standard Library Utilities**: Leveraging `java.util.Arrays` for optimized sorting algorithms.
- **String Serialization**: Utilizing `Arrays.toString` for human-readable array representation.

## 🏗️ Implementation Details
- **The sort() Method**: Uses a Dual-Pivot Quicksort algorithm provided by the Java Standard Library, which offers O(n log(n)) performance, making it efficient for various data sizes.
- **In-place Modification**: The sorting is performed directly on the `raceTimes` array, meaning the original order is updated without requiring extra memory for a new array.
- **String Formatting**: `Arrays.toString` handles the inclusion of brackets `[]` and comma-space delimiters `, ` automatically, fulfilling the specific output requirement.

### 🧠 Efficiency Justification
The decision to use `Arrays.sort()` over a manual sorting implementation (like Bubble Sort) is based on computational efficiency:

* **Performance**: `Arrays.sort()` implements the **Dual-Pivot Quicksort** algorithm.
* **Time Complexity**: It offers **$O(n \log n)$** performance, which is significantly faster than $O(n^2)$ algorithms for large datasets.
* **Stability**: It is highly optimized for the Java Virtual Machine (JVM), reducing both execution time and memory overhead.

## 📋 Expected result
```text
[1, 2, 4, 7, 9]
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── RaceResults.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

import java.util.Arrays;

public class RaceResults {
    public static void main(String[] args) {
        int[] raceTimes = {7, 2, 9, 4, 1};
        Arrays.sort(raceTimes);
        System.out.println(Arrays.toString(raceTimes));
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
