# Java Stream API Learning Project

## Project Description

This project is designed to facilitate the learning and demonstration of the **Java 8 Streams API**. Java Streams can be visualized as the streaming or sequencing of data from a specific source, such as an Array, Collection, or File I/O. The primary goal is to master the use of **Pipelines**, which are chains of stream operations used to manipulate data elements quickly and easily without modifying the original source.

---

## Core Concepts

* **Not a Data Structure:** A stream is not a data structure and does not store elements.


* **Ordering:** Streams maintain the same ordering of data elements as found in the source.


* **Lazy Evaluation:** Intermediate operations are not executed until a terminal operation is initiated, optimizing performance by consuming source elements only as needed.


* **Intermediate Operations:** Operations like `filter()` and `map()` that return a new stream for further processing.


* **Terminal Operations:** Operations like `forEach()` and `collect()` that consume the stream, after which it can no longer be used.



---

## Use Cases (UC)

### UC 2.1: Stream Creation and Iteration

* **Objective:** Ability to create a stream and iterate to show each element.


* **Method:** Use the `stream.forEach` terminal operation to loop over each element.



### UC 2.2: Element Transformation

* **Objective:** Ability to transform each element to a `double` and store the result.


* **Method:** Use the `stream.map` intermediate operation to map elements into new data.



### UC 2.3: Result Collection

* **Objective:** Ability to store the transformed `double` values into a new `List`.


* **Method:** Use the `stream.collect` terminal operation to extract data from the stream.



### UC 2.4: Data Filtering

* **Objective:** Ability to filter even numbers from a number stream and store the result.


* **Method:** Use the `stream.filter` operation to produce a new stream containing elements that pass a specific predicate test.



### UC 2.5: Finding the First Element

* **Objective:** Ability to peek and show the first even number in the number stream.


* **Method:** Use the `stream.findFirst` function.



### UC 2.6: Min and Max Operations

* **Objective:** Ability to find the minimum and maximum even numbers in the number stream.


* **Method:** Use the `stream.min` and `max` terminal operations.



### UC 2.7: Aggregate Operations

* **Objective:** Ability to find the sum and the average in the number stream.


* **Method:** Use reduction operations such as `sum` and `average`.



### UC 2.8: Matching Operations

* **Objective:** Ability to find if all numbers or at least one number in the stream is even.


* **Method:** Use `stream.allMatch` and `anyMatch` functions.

### UC 2.9: Stream Sorting

* **Objective:** Ability to sort the number stream in ascending order.


* **Method:** Use the `stream.sorted` intermediate operation.

