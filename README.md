# Absolute Power Ranking: Custom Comparators (JavaBasics_Task_367_V0.1)

## 📖 Description
Standard sorting algorithms typically follow the natural ordering of data types. However, specific business logic often requires custom comparison rules. This project demonstrates the power of the **`Comparator<T>`** functional interface combined with lambda expressions. We implement a sorting mechanism for athlete results where the "power of the blow" is measured by its absolute value, regardless of direction (sign). This approach allows for flexible data organization without modifying the original data structure.

## 📋 Requirements Compliance
- **Custom Comparison Logic**: Developed a rule to compare integers based on `Math.abs(n)`.
- **Lambda Integration**: Used a concise lambda expression `(a, b) -> ...` to define the comparator inline.
- **In-Place Sorting**: Utilized `List.sort()` (or `Collections.sort`) to organize the existing dataset.
- **Data Integrity**: Maintained the original signs of the numbers while achieving the required absolute order.

## 🚀 Architectural Stack
- Java 8+ (Functional Interfaces, Comparators, Collections API)

## 🏗️ Implementation Details
- **Comparator<Integer>**: The functional contract defining how two results should be ranked.
- **RankingLauncherApp**: The entry point that initializes the results, applies the custom sort, and displays the outcome.

## 📋 Expected result
```text
Sorted results (by absolute power): [0, -2, 3, -5, 7]
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_367/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── RankingLauncherApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class RankingLauncherApp {

    public static void main(String[] args) {

        List<Integer> results = new ArrayList<>(Arrays.asList(-5, 3, -2, 7, 0));

        Comparator<Integer> absoluteComparator = (a, b) -> Integer.compare(Math.abs(a), Math.abs(b));

        results.sort(absoluteComparator);

        System.out.println("Sorted results (by absolute power): " + results);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
