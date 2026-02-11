# Letter Frequency Counter (JavaBasics_Task_102_V0.1)

## 📖 Description
This project implements a frequency analysis tool for a specific set of characters ('a', 'b', 'c'). It processes a character array and uses a separate integer array to track how many times each character appears, demonstrating efficient data categorization logic.

## 📋 Requirements Compliance
**Count occurrences of 'a', 'b', and 'c' in a given array and output the counts as an array.**

**Requirements:**
- Input array: `['a', 'b', 'c', 'a', 'b', 'a']`.
- Use an integer array to store counters for each letter.
- Perform sequential traversal of the input data.
- Output the frequency results using `Arrays.toString`.
- Expected output: `[3, 2, 1]` (3 for 'a', 2 for 'b', 1 for 'c').

## 🚀 Architectural Stack
- **Frequency Mapping**: Using array indices as symbolic representations of characters.
- **Linear Iteration**: Single-pass processing for optimal performance.

## 🏗️ Implementation Details
- **Counter Array Mapping**: We allocate an `int[3]` array. By convention, `index 0` maps to 'a', `index 1` to 'b', and `index 2` to 'c'.
- **Single Pass Traversal**: The program uses an enhanced `for` loop to visit each element exactly once, making the logic very efficient.

## 📋 Expected result
```text
[3, 2, 1]
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── LetterCounter.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

import java.util.Arrays;

public class LetterCounter {
    public static void main(String[] args) {
        char[] letters = {'a', 'b', 'c', 'a', 'b', 'a'};
        int[] counts = new int[3];

        for (char letter : letters) {
            if (letter == 'a') counts[0]++;
            else if (letter == 'b') counts[1]++;
            else if (letter == 'c') counts[2]++;
        }
        System.out.println(Arrays.toString(counts));
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
