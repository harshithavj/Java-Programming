
# Day 07 – Type Casting in Java

## Overview

Type casting is the process of converting a value from one data type into another data type.

Java supports two main types of type casting:

1. Widening Casting (Implicit Casting)
2. Narrowing Casting (Explicit Casting)

## 1. Widening Casting (Implicit Casting)

Widening casting is the process of converting a smaller data type into a larger data type.

### Key Points

- It is performed automatically by Java.
- No explicit casting operator is required.
- It generally preserves the value.
- It is also known as implicit conversion.

### Conversion Order

```text
byte → short → int → long → float → double

char → int → long → float → double
```

### Example

```java
int number = 100;

double result = number;

System.out.println("Integer Value: " + number);
System.out.println("Double Value: " + result);
```

**Output:**

```text
Integer Value: 100
Double Value: 100.0
```

Here, Java automatically converts the integer value into a double value.

## 2. Narrowing Casting (Explicit Casting)

Narrowing casting is the process of converting a larger data type into a smaller data type.

### Key Points

- It must be performed manually.
- An explicit casting operator is required.
- It may result in data loss.
- It is also known as explicit conversion.

### Syntax

```java
smallerDataType variable = (smallerDataType) value;
```

### Example

```java
double number = 99.99;

int result = (int) number;

System.out.println("Double Value: " + number);
System.out.println("Integer Value: " + result);
```

**Output:**

```text
Double Value: 99.99
Integer Value: 99
```

Here, the decimal portion is removed when the double value is converted into an integer.

## 3. Type Casting Between Different Data Types

### A. Integer to Float

An integer value can be automatically converted into a float value.

```java
int marks = 85;
float percentage = marks;

System.out.println(percentage);
```

**Output:**

```text
85.0
```

### B. Double to Integer

A double value can be converted into an integer using explicit casting.

```java
double value = 45.75;
int convertedValue = (int) value;

System.out.println(convertedValue);
```

**Output:**

```text
45
```

### C. Character to Integer

A character can be converted into its numeric Unicode value.

```java
char character = 'A';
int numericValue = character;

System.out.println(numericValue);
```

**Output:**

```text
65
```

### D. Integer to Character

An integer can be explicitly converted into a character.

```java
int numericValue = 66;
char character = (char) numericValue;

System.out.println(character);
```

**Output:**

```text
B
```

## 4. Difference Between Widening and Narrowing Casting

| Widening Casting | Narrowing Casting |
|---|---|
| Smaller to larger data type | Larger to smaller data type |
| Automatic conversion | Manual conversion |
| No explicit cast required | Explicit cast required |
| Usually preserves the value | May cause data loss |
| Example: int to double | Example: double to int |


## 5. Key Learnings

1. Understood the meaning of type casting in Java.
2. Learned automatic type conversion through widening casting.
3. Practiced manual type conversion through narrowing casting.
4. Understood the difference between implicit and explicit casting.
5. Learned how to convert numeric values between different data types.
6. Practiced character and integer conversions.


### Day-07 Completed
