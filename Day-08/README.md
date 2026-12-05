
# Day 08 – User Input in Java Using Scanner

## Overview

The Scanner class is available in the `java.util` package and allows users to enter values through the keyboard while a program is running.

Instead of assigning values directly to variables, we can accept input dynamically from the user.

## 1. What is the Scanner Class?

The Scanner class is used to read input from different sources, including keyboard input.

To use Scanner, we need to import the `java.util.Scanner` package.

**Syntax:**

```java
import java.util.Scanner;
```

## 2. Creating a Scanner Object

To accept input from the keyboard, we create a Scanner object.

**Syntax:**

```java
Scanner sc = new Scanner(System.in);
```

### Explanation

- `Scanner` – Class name.
- `sc` – Scanner object reference.
- `new` – Keyword used to create an object.
- `System.in` – Reads input from the keyboard.

## 3. Different Scanner Methods

Java provides different methods to accept different types of input.

| Method | Purpose |
|---|---|
| `nextInt()` | Reads an integer value |
| `nextLong()` | Reads a long value |
| `nextFloat()` | Reads a float value |
| `nextDouble()` | Reads a double value |
| `next()` | Reads a single word |
| `nextLine()` | Reads an entire line |
| `nextBoolean()` | Reads a boolean value |

## 4. Taking Integer Input

The `nextInt()` method is used to accept integer values from the user.

**Syntax:**

```java
int number = sc.nextInt();
```

## 5. Taking String Input

There are two commonly used methods for accepting String input.

### A. Using `next()`

The `next()` method reads only one word and stops when it encounters whitespace.

**Syntax:**

```java
String language = sc.next();
```

### B. Using `nextLine()`

The `nextLine()` method reads the entire line, including spaces.

**Syntax:**

```java
String name = sc.nextLine();
```

## 6. Taking Different Data Types as Input

We can use multiple Scanner methods in a single program to accept different types of values.

Common input types include:

- Integer
- Long
- Float
- Double
- String
- Boolean

## 7. Difference Between `next()` and `nextLine()`

| `next()` | `nextLine()` |
|---|---|
| Reads one word | Reads an entire line |
| Stops at whitespace | Stops when Enter is pressed |
| Does not include spaces | Can include spaces |

**Example input:** `Java Programming`

- `next()` reads: `Java`
- `nextLine()` reads: `Java Programming`

## 8. Using `nextInt()` with `nextLine()`

A common issue occurs when `nextLine()` is used immediately after `nextInt()`.

**Incorrect approach:**

```java
int age = sc.nextInt();
String name = sc.nextLine();
```

The `nextLine()` method may consume the leftover newline character instead of waiting for the name.

**Correct approach:**

```java
int age = sc.nextInt();
sc.nextLine();

String name = sc.nextLine();
```

The additional `nextLine()` consumes the remaining newline before reading the full name.

## 9. Closing the Scanner

After completing input operations, the Scanner can be closed using:

```java
sc.close();
```

This releases its resources. Closing a Scanner connected to `System.in` also closes standard input, so avoid closing it if the program needs to read more input later.

## 11. Key Learnings

1. Understood the purpose of the Scanner class.
2. Learned how to import `java.util.Scanner`.
3. Practiced creating a Scanner object.
4. Learned different Scanner methods for accepting input.
5. Understood the difference between `next()` and `nextLine()`.
6. Learned how to accept multiple data types in a single program.
7. Understood how to close a Scanner object.

### Day 08 Completed
