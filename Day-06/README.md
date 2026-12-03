
# Day 07 – Data Types in Java

## Overview

Data types specify the type of value that a variable can store. Java is a statically typed programming language, which means every variable must be declared with a data type before it is used.

Java data types are mainly classified into two categories:

1. Primitive Data Types
2. Non-Primitive Data Types

## 1. Primitive Data Types

Primitive data types are the basic built-in data types in Java. Java provides eight primitive data types.

### A. Integer Data Types

Integer data types are used to store whole numbers without decimal values.

**1. byte**

- Size: 8 bits (1 byte)
- Range: -128 to 127
- Used to store small integer values.

```java
byte age = 20;
System.out.println(age);
```

**2. short**

- Size: 16 bits (2 bytes)
- Range: -32,768 to 32,767
- Used to store integer values within its range.

```java
short year = 2026;
System.out.println(year);
```

**3. int**

- Size: 32 bits (4 bytes)
- Range: -2³¹ to 2³¹ - 1
- Commonly used for storing integer values.

```java
int salary = 45000;
System.out.println(salary);
```

**4. long**

- Size: 64 bits (8 bytes)
- Range: -2⁶³ to 2⁶³ - 1
- Used to store very large integer values.
- Use the `L` suffix for long literals.

```java
long population = 8000000000L;
System.out.println(population);
```

### B. Floating-Point Data Types

Floating-point data types are used to store numbers containing decimal values.

**5. float**

- Size: 32 bits (4 bytes)
- Used to store decimal numbers with single precision.
- Use the `f` or `F` suffix.

```java
float percentage = 85.5f;
System.out.println(percentage);
```

**6. double**

- Size: 64 bits (8 bytes)
- Used to store decimal numbers with double precision.
- Provides greater precision than float.

```java
double price = 999.99;
System.out.println(price);
```

### C. Character Data Type

**7. char**

- Size: 16 bits (2 bytes)
- Used to store a single character.
- Character values are enclosed in single quotes.
- Supports UTF-16 code units.

```java
char grade = 'A';
System.out.println(grade);
```

### D. Boolean Data Type

**8. boolean**

- Used to store logical values.
- It accepts only `true` or `false`.

```java
boolean isJavaEasy = true;
System.out.println(isJavaEasy);
```

## 2. Non-Primitive Data Types

Non-primitive data types are used to store references to objects. They include classes, arrays, interfaces, and other reference types.

### A. String

A String is used to store a sequence of characters. In Java, String is a predefined class.

```java
String language = "Java";
System.out.println(language);
```

### B. Array

An array is used to store multiple values of the same data type in a single variable.

```java
int[] numbers = {10, 20, 30};

for (int number : numbers) {
    System.out.println(number);
}
```

## 3. Difference Between Primitive and Non-Primitive Data Types

| Primitive Data Types | Non-Primitive Data Types |
|---|---|
| Built-in data types | Reference types |
| Store values directly | Store references to objects |
| Have fixed sizes for each type | Size depends on the type and object |
| Cannot call methods on primitive values | Can access methods and members where supported |
| Examples: int, char, boolean | Examples: String, arrays, classes |

## 4. Summary of Primitive Data Types

| Data Type | Size | Example |
|---|---:|---|
| byte | 8 bits | `byte a = 20;` |
| short | 16 bits | `short b = 1000;` |
| int | 32 bits | `int c = 45000;` |
| long | 64 bits | `long d = 8000000000L;` |
| float | 32 bits | `float e = 85.5f;` |
| double | 64 bits | `double f = 999.99;` |
| char | 16 bits | `char g = 'A';` |
| boolean | JVM-dependent | `boolean h = true;` |


## 5. Key Learnings

1. Understood the meaning and importance of data types in Java.
2. Learned all eight primitive data types.
3. Understood the difference between integer and floating-point data types.
4. Learned how to declare character and boolean variables.
5. Understood non-primitive data types through String and array examples.
6. Practiced declaring variables and displaying their values.

### Day-06 Completed
