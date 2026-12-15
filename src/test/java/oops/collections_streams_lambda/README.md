# Java Collections, Lambda Expressions & Stream API

This repository contains my Java practice and learning notes on Collections Framework, Lambda Expressions, and Stream API.

## 1. Java Collections Framework

The Java Collections Framework provides classes and interfaces to store, manage, and manipulate groups of objects dynamically.

### Main Collection Types

| Interface | Description | Implementations |
|---|---|---|
| List | Maintains insertion order and allows duplicates | ArrayList, LinkedList, Vector |
| Set | Stores unique elements | HashSet, LinkedHashSet, TreeSet |
| Queue | Used for processing elements in sequence | PriorityQueue, ArrayDeque |
| Map | Stores data in key-value pairs | HashMap, LinkedHashMap, TreeMap |

**Important Methods:**

- `add()` – Adds an element.
- `remove()` – Removes an element.
- `get()` – Retrieves an element using its index.
- `set()` – Updates an element.
- `contains()` – Checks whether an element exists.
- `size()` – Returns the number of elements.
- `clear()` – Removes all elements.
- `put()` – Adds or updates a key-value pair.
- `get()` – Retrieves a value using its key.

## 2. Lambda Expressions

Lambda Expressions were introduced in Java 8. They provide a concise way to implement functional interfaces.

A functional interface contains exactly one abstract method.

**Syntax:**

```java
(parameters) -> expression
```

Example:

```java
interface Greeting {
    void sayHello();
}

public class Main {
    public static void main(String[] args) {
        Greeting g = () -> System.out.println("Hello Java");
        g.sayHello();
    }
}
```

**Common Functional Interfaces:**

- `Predicate<T>` – Tests a condition and returns a boolean.
- `Function<T, R>` – Accepts an input and returns a result.
- `Consumer<T>` – Accepts an input and performs an operation.
- `Supplier<T>` – Supplies a value without accepting input.

## 3. Stream API

Stream API was introduced in Java 8. It allows us to process collection data using operations such as filtering, sorting, mapping, and counting.

**Important Stream Methods:**

| Method | Description |
|---|---|
| `stream()` | Creates a stream |
| `filter()` | Filters elements based on a condition |
| `map()` | Transforms elements |
| `sorted()` | Sorts elements |
| `distinct()` | Removes duplicates |
| `count()` | Counts elements |
| `forEach()` | Performs an operation on each element |
| `collect()` | Collects processed elements |
| `reduce()` | Combines elements into one result |

**Example:**

```java
List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);

numbers.stream()
       .filter(n -> n % 2 == 0)
       .forEach(System.out::println);
```

Output:

```text
10
20
30
```

