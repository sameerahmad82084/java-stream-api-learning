# **Java Stream API | Concepts & Hands-on Practice**

A structured Java project demonstrating the practical application of the **Java Stream API and Collectors framework** through employee-based and integer-based data processing problems.

This repository focuses on writing clean, concise, and functional Java code to perform grouping, partitioning, filtering, mapping, aggregation, and data transformation operations without relying on traditional iterative approaches.

## Overview

The project demonstrates how Java Streams can simplify collection processing and how multiple Collectors can be combined to solve real-world data manipulation problems.

**Current implementations:**

- `groupingBy()` – Grouping elements based on department and other attributes.
- `partitioningBy()` – Dividing elements into two groups based on conditions.
- `toMap()` – Converting stream elements into key-value pairs.
- `filtering()` – Filtering elements within downstream collectors.
- `mapping()` – Transforming elements into specific attributes.
- `counting()` – Counting elements within groups.
- `averagingInt()` / `averagingDouble()` – Calculating average values.
- `summingInt()` – Calculating total values.
- `maxBy()` / `minBy()` – Finding maximum and minimum elements.
- `collectingAndThen()` – Applying additional transformations after collection.
- `joining()` – Combining multiple string elements into a single string using delimiters, prefixes, and suffixes.
- `summarizingInt()` – Calculating count, sum, minimum, maximum, and average in a single operation.

## Implementation Highlights

### 1. Grouping and Aggregation

Implemented department-wise employee grouping and salary analysis.

**Examples:**

- Group employees by department.
- Calculate average and total salary per department.
- Identify the highest-paid and lowest-paid employees in each department.
- Group employees based on age.
- Filter employees earning above a specified salary within each department.

### 2. Conditional Partitioning

Implemented two-way classification using `partitioningBy()`.

**Examples:**

- Separate employees earning above ₹50,000 from the remaining employees.
- Calculate employee count and average salary in both groups.
- Identify maximum and minimum salary in each group.
- Partition employees based on age and department.
- Extract employee names using downstream mapping.

### 3. Key-Value Mapping

Implemented `toMap()` to convert stream elements into key-value pairs.

**Examples:**

- Convert numbers into their corresponding squares and doubles.
- Create maps using custom key and value mapping functions.
- Handle duplicate keys using merge functions.
- Understand the difference between `toMap()` and `groupingBy()`.

### 4. String Joining

Implemented `joining()` to combine multiple elements into a single string.

**Examples:**

- Join elements without a delimiter.
- Join elements using custom delimiters.
- Add prefixes and suffixes to joined strings.
- Filter and transform elements before joining.

### 5. Statistical Analysis

Implemented `summarizingInt()` to calculate multiple statistics in a single operation.

**Examples:**

- Calculate count, sum, minimum, maximum, and average.
- Generate statistics for even and odd numbers.
- Apply filtering before statistical calculations.
- Perform statistical analysis after transforming elements.

## Technical Skills Demonstrated

| Area | Concepts |
|---|---|
| Programming Language | Java |
| Functional Programming | Lambda Expressions, Method References |
| Stream Processing | Stream API, Collectors |
| Data Grouping | groupingBy(), partitioningBy() |
| Key-Value Mapping | toMap(), Merge Functions |
| Data Transformation | mapping(), filtering() |
| Data Aggregation | counting(), summingInt(), averagingInt() |
| Data Comparison | maxBy(), minBy(), Comparator |
| String Processing | joining() |
| Statistical Analysis | summarizingInt(), IntSummaryStatistics |
| Result Processing | collectingAndThen(), Optional |

## Key Learnings

- Combining multiple downstream collectors to solve complex data-processing problems.
- Understanding the difference between grouping and partitioning.
- Creating different Map structures from collections.
- Understanding key-value mapping and duplicate-key handling.
- Performing aggregation and transformation operations using functional programming.
- Combining string elements using different joining configurations.
- Calculating multiple statistical values in a single Stream operation.
- Working with `Optional` when handling maximum and minimum results.
- Writing readable and reusable Stream API pipelines.