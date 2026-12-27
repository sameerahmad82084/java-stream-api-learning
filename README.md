# **Java Stream API | Concepts & Hands-on Practice**

    A structured Java project demonstrating the practical application of the **Java Stream API and Collectors framework** through employee-based data processing problems.

    This repository focuses on writing clean, concise, and functional Java code to perform grouping, partitioning, filtering, aggregation, and transformation operations without relying on traditional iterative approaches.

    ## Overview

    The project demonstrates how Java Streams can simplify collection processing and how multiple Collectors can be combined to solve real-world data manipulation problems.

    **Current implementations:**

    - `groupingBy()` – Grouping employees based on department and other attributes.
    - `partitioningBy()` – Dividing employees into two groups based on conditions.
    - `filtering()` – Filtering elements within downstream collectors.
    - `mapping()` – Transforming Employee objects into specific attributes.
    - `counting()` – Counting elements within groups.
    - `averagingInt()` / `averagingDouble()` – Calculating average salary.
    - `summingInt()` – Calculating total salary.
    - `maxBy()` / `minBy()` – Finding maximum and minimum elements.
    - `collectingAndThen()` – Applying additional transformations after collection.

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

    ## Technical Skills Demonstrated

    | Area                   | Concepts                                 |
    | ---------------------- | ---------------------------------------- |
    | Programming Language   | Java                                     |
    | Functional Programming | Lambda Expressions, Method References    |
    | Stream Processing      | Stream API, Collectors                   |
    | Data Grouping          | groupingBy(), partitioningBy()           |
    | Data Transformation    | mapping(), filtering()                   |
    | Data Aggregation       | counting(), summingInt(), averagingInt() |
    | Data Comparison        | maxBy(), minBy(), Comparator             |
    | Result Processing      | collectingAndThen(), Optional            |

    ## Key Learnings

    - Combining multiple downstream collectors to solve complex data-processing problems.
    - Understanding the difference between grouping and partitioning.
    - Creating different Map structures from collections.
    - Performing aggregation and transformation operations using functional programming.
    - Working with `Optional` when handling maximum and minimum results.
    - Writing readable and reusable Stream API pipelines.