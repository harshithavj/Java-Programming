# Day 04 – Arrays in Java

## 1. Introduction to Arrays

An array in Java is a data structure used to store multiple values of the same data type under a single variable name.

Instead of declaring separate variables for each value, arrays allow us to store and manage multiple elements efficiently.

**Example:**

```java
int[] numbers = {10, 20, 30, 40, 50};
```

In Java, arrays are objects, and their elements are accessed using indexes.

### Characteristics of Arrays

- Arrays store elements of the same data type.
- Array indexing starts from 0.
- Arrays have a fixed size after creation.
- Elements are stored in indexed positions.
- Arrays can store primitive values and object references.
- Java automatically initializes array elements with default values.


---

## 2. Array Declaration

Array declaration specifies the data type and variable name of an array.

**Syntax:**

```java
dataType[] arrayName;
```

**Example:**

```java
int[] numbers;
double[] prices;
char[] letters;
String[] names;
```

Java also supports the following declaration syntax:

```java
int numbers[];
```

---

## 3. Array Initialization

Array initialization refers to assigning values to an array.

### 3.1 Static Initialization

Values are assigned directly during declaration.

```java
int[] numbers = {10, 20, 30, 40, 50};
```

### 3.2 Dynamic Initialization

An array is created using the `new` keyword, and values are assigned separately.

```java
int[] numbers = new int[2];

numbers[0] = 10;
numbers[1] = 20;
```

### 3.3 Array Initialization Using the new Keyword

```java
int[] numbers = new int[]{10, 20, 30};
```

The array is created with the specified values.

---

## 4. Accessing Array Elements

Array elements are accessed using their index positions. Indexing starts from 0.

**Example:**

```java
int[] numbers = {10, 20, 30, 40, 50};

System.out.println(numbers[0]);
System.out.println(numbers[2]);
System.out.println(numbers[4]);
```

**Output:**

```text
10
30
50
```

### 5. Important Points

- First element: `array[0]`
- Second element: `array[1]`
- Last element: `array[array.length - 1]`

Accessing an invalid index results in `ArrayIndexOutOfBoundsException`.

---

## 6. Finding the Length of an Array

The `length` property returns the total number of elements in an array.

**Example:**

```java
int[] numbers = {10, 20, 30, 40, 50};

System.out.println(numbers.length);
```

**Output:**

```text
5
```

Note: Array `length` is a property, not a method. Do not write `numbers.length()`.

---

## 7. Traversing an Array

Array traversal means accessing each element of an array one by one.

Java provides different ways to traverse arrays.

### 7.1 Using For Loop

```java
int[] numbers = {10, 20, 30, 40, 50};

for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}
```

### 7.2 Using Enhanced For Loop

```java
int[] numbers = {10, 20, 30, 40, 50};

for (int num : numbers) {
    System.out.println(num);
}
```
---

## 8. Modifying Array Elements

Array elements can be modified by assigning a new value to an existing index.

**Example:**

```java
int[] numbers = {10, 20, 30, 40};

numbers[2] = 100;

for (int num : numbers) {
    System.out.println(num);
}
```

**Output:**

```text
10
20
100
40
```

---

## 9. Copying Arrays

Java provides different ways to copy an array.

### 9.1 Using Arrays.copyOf()

```java
import java.util.Arrays;

int[] original = {10, 20, 30};

int[] copied = Arrays.copyOf(original, original.length);

System.out.println(Arrays.toString(copied));
```

### 9.2 Using System.arraycopy()

```java
int[] original = {10, 20, 30};
int[] copied = new int[3];

System.arraycopy(original, 0, copied, 0, original.length);
```

### 9.3 Using clone()

```java
int[] original = {10, 20, 30};

int[] copied = original.clone();
```

These methods create a new array. For object arrays, they perform shallow copies of the element references.

---

## 10. Types of Arrays in Java

Java supports different types of arrays based on their dimensions.

### 10.1 One-Dimensional Array

A one-dimensional array stores elements in a single sequence.

```java
int[] numbers = {10, 20, 30, 40};
```

### 10.2 Two-Dimensional Array

A two-dimensional array stores elements in rows and columns.

```java
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};
```

Accessing elements:

```java
System.out.println(matrix[0][1]);
```

Output:

```text
2
```

Traversing a two-dimensional array:

```java
for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        System.out.print(matrix[i][j] + " ");
    }
    System.out.println();
}
```
---

## 11. Arrays Class in Java

Java provides a predefined utility class called `Arrays` in the `java.util` package.

It provides useful methods to perform operations on arrays.

Import statement:

```java
import java.util.Arrays;
```

---

## 12. Types of Errors in Array Operations

### ArrayIndexOutOfBoundsException

Occurs when accessing an index outside the valid array range.

```java
int[] arr = {10, 20, 30};

System.out.println(arr[5]);
```

### NullPointerException

Can occur when accessing an array through a reference that has not been assigned an array object.

```java
int[] arr = null;

System.out.println(arr.length);
```

### NegativeArraySizeException

Occurs when creating an array with a negative size.

```java
int[] arr = new int[-5];
```

---

## 13. Advantages of Arrays

- Store multiple values using a single variable.
- Provide direct access to elements using indexes.
- Support easy traversal and modification.
- Help organize related data.
- Provide a foundation for working with collections and other Java concepts.

## 14. Limitations of Arrays

- Fixed size after creation.
- Store elements of a single declared type.
- Insertion and deletion require shifting or copying elements when preserving the remaining contents.
- Invalid index access causes runtime exceptions.

---

## 15. Conclusion

Arrays are an important feature of Java used to store and manage multiple values of the same data type. Understanding their structure, operations, dimensions, and predefined utility methods provides a strong foundation for developing Java applications.

**Day 04 Status: Completed**