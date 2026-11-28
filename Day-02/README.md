# Day 02 – Operators in Java

## 1. Overview

Operators in Java are special symbols used to perform operations on variables and values. They are essential for performing calculations, comparing values, assigning data, and evaluating logical conditions.

## 2. Types of Operators in Java

Java provides several categories of operators:

### 2.1 Arithmetic Operators

Arithmetic operators are used to perform mathematical calculations.

| Operator | Operation | Example |
|---|---|---|
| `+` | Addition | `a + b` |
| `-` | Subtraction | `a - b` |
| `*` | Multiplication | `a * b` |
| `/` | Division | `a / b` |
| `%` | Modulus (remainder) | `a % b` |

### 2.2 Relational Operators

Relational operators compare two values and return a boolean result (`true` or `false`).

| Operator | Meaning |
|---|---|
| `==` | Equal to |
| `!=` | Not equal to |
| `>` | Greater than |
| `<` | Less than |
| `>=` | Greater than or equal to |
| `<=` | Less than or equal to |

### 2.3 Logical Operators

Logical operators are used to combine or reverse boolean conditions.

| Operator | Meaning |
|---|---|
| `&&` | Logical AND |
| `&#124;&#124;`| Logical OR |
| `!` | Logical NOT |

### 2.4 Assignment Operators

Assignment operators assign values to variables or update their existing values.

| Operator | Example | Equivalent Expression |
|---|---|---|
| `=` | `a = 10` | Assign 10 to a |
| `+=` | `a += 5` | `a = a + 5` |
| `-=` | `a -= 5` | `a = a - 5` |
| `*=` | `a *= 5` | `a = a * 5` |
| `/=` | `a /= 5` | `a = a / 5` |
| `%=` | `a %= 5` | `a = a % 5` |

### 2.5 Unary Operators

Unary operators operate on a single operand.

| Operator | Meaning |
|---|---|
| `+` | Unary plus |
| `-` | Unary minus |
| `++` | Increment by 1 |
| `--` | Decrement by 1 |
| `!` | Logical complement |

### Pre-Increment and Post-Increment

Pre-increment means:
1. First, increase the variable by 1.
2. Then, use the updated value.
Example:
int a=5
int result = ++a;
-> First 'a' gets updated to 6 and then it is stored

Post-increment means:
1. First, use the current value.
2. Then, increase the variable by 1.
Example:
int a=5;
int result = a++;
-> The value of 'a' is used first i.e 5 and then 'a' gets updated to 6

The same works well with Pre-decrement and Post-decrement

### 2.6 Bitwise Operators

Bitwise operators perform operations on individual bits of integer values.

| Operator | Meaning |
|---|---|
| `&` | Bitwise AND |
| `&#124;` | Bitwise OR |
| `^` | Bitwise XOR |
| `~` | Bitwise Complement |

### 2.7 Shift Operators

Shift operators move the bits of a number to the left or right.

| Operator | Meaning |
|---|---|
| `<<` | Left shift |
| `>>` | Signed right shift |
| `>>>` | Unsigned right shift |

### 2.8 Ternary Operator

The ternary operator is a shorthand for an if-else expression.

**Syntax:**

`condition ? expression1 : expression2;`

Example:

`int max = (a > b) ? a : b;`

## 3. Practical Implementation

Implemented Java programs to understand:
- Arithmetic calculations.
- Comparison of two numbers.
- Evaluation of logical conditions.
- Assignment operations.
- Pre-increment and post-increment.
- Bitwise operations.
- Ternary operator usage.

## 4. Key Learnings

- Understood the different categories of Java operators.
- Learned how operators work with variables and values.
- Practiced evaluating arithmetic and logical expressions.
- Understood the difference between pre-increment and post-increment.
- Explored bitwise and shift operations.

## 5. Conclusion

Java operators form the foundation of expression evaluation and decision-making in programming. Understanding their behavior is essential for writing efficient Java programs and solving programming problems.

**Day 02 Status: Completed**