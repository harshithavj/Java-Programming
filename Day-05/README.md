
# Day 05 – Strings in Java

## Overview

A String is a sequence of characters used to represent text. Java provides the built-in `String` class to store and work with text.

This practice covers String declaration, initialization, accessing characters, finding length, concatenation, comparison, and converting letter cases.

## Concepts Covered

### 1. String Declaration

String declaration means creating a String variable without assigning a value initially.

```java
String message;
```

### 2. String Initialization

Initialization means assigning a value to a String variable.

```java
message = "Hello";
```

Declaration and initialization can also be performed together:

```java
String language = "Java";
```

### 3. Printing a String

The `System.out.println()` statement is used to display String values.

```java
String message = "Welcome to Java";

System.out.println(message);
```

**Output:**
```text
Welcome to Java
```

### 4. Accessing Characters Using `charAt()`

The `charAt()` method returns the character present at a specified index.

- String indexing starts from `0`.
- The first character is at index `0`.
- The second character is at index `1`.

**Syntax:**
```java
stringName.charAt(index);
```

**Example:**
```java
String language = "Java";

System.out.println(language.charAt(0));
System.out.println(language.charAt(2));
```

**Output:**
```text
J
v
```

### 5. Finding String Length Using `length()`

The `length()` method returns the total number of characters in a String, including spaces.

**Syntax:**
```java
stringName.length();
```

**Example:**
```java
String language = "Java";

System.out.println(language.length());
```

**Output:**
```text
4
```

### 6. String Concatenation

Concatenation means joining two or more Strings using the `+` operator.

**Example:**
```java
String first = "Hello";
String second = "Java";

String result = first + " " + second;

System.out.println(result);
```

**Output:**
```text
Hello Java
```

### 7. Comparing Strings Using `equals()`

The `equals()` method compares the content of two Strings and returns a boolean value.

- Returns `true` if both Strings have the same content.
- Returns `false` if their content is different.

**Example:**
```java
String first = "Java";
String second = "Java";

System.out.println(first.equals(second));
```

**Output:**
```text
true
```

### 8. Converting Strings to Uppercase and Lowercase

Java provides two methods to change the letter case of a String.

**`toUpperCase()`**

Converts letters into uppercase.

**`toLowerCase()`**

Converts letters into lowercase.

**Example:**
```java
String language = "Java";

System.out.println(language.toUpperCase());
System.out.println(language.toLowerCase());
```

**Output:**
```text
JAVA
java
```

## Key Learnings

1. Understood how to declare and initialize String variables.
2. Learned how to display String values.
3. Understood String indexing and character access.
4. Learned to find the length of a String.
5. Practiced joining Strings using concatenation.
6. Understood how to compare String contents.
7. Learned basic String case-conversion methods.

### Day-05 Completed