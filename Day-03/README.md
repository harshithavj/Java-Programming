# Day 03 – Conditional Statements in Java

## 1. Overview

Conditional statements in Java are used to control the flow of program execution based on specific conditions.

They allow a program to make decisions and execute different blocks of code depending on whether a condition evaluates to true or false.

## 2. Types of Conditional Statements

### 2.1 If Statement

The if statement executes a block of code only when the specified condition is true.

**Syntax:**
```java
if (condition) {
    // Code to execute
}
```

### 2.2 If-Else Statement

The if-else statement executes one block when the condition is true and another block when the condition is false.

**Syntax:**
```java
if (condition) {
    // Executes if true
} else {
    // Executes if false
}
```

### 2.3 Else-If Ladder

The else-if ladder is used to check multiple conditions sequentially. The first condition that evaluates to true gets executed.

**Syntax:**
```java
if (condition1) {
    // Block 1
} else if (condition2) {
    // Block 2
} else {
    // Default block
}
```

### 2.4 Nested If Statement

A nested if statement is an if statement placed inside another if statement. It is used when a decision depends on another condition.

**Syntax:**
```java
if (condition1) {
    if (condition2) {
        // Code execution
    }
}
```

### 2.5 Switch Statement

The switch statement is used to execute a particular block of code based on the value of an expression.

**Syntax:**
```java
switch (expression) {
    case 1:
        // Code
        break;

    case 2:
        // Code
        break;

    default:
        // Default code
}
```

### 2.6 For Loop

The for loop is an entry-controlled loop used to execute a block of statements repeatedly for a specified number of iterations.

Syntax:

for (initialization; condition; update) {
    // Statements
}

Components:

Initialization: Initializes the loop control variable.

Condition: Determines whether the loop should continue executing.

Update: Increments or decrements the loop variable after each iteration.

Example:

for (int i = 1; i <= 5; i++) {
    System.out.print(i+" ");
}

### 2.7 Enhanced For Loop (For-Each Loop)

The enhanced for loop is used to traverse arrays and collections without explicitly managing an index.

It provides a simpler way to access each element sequentially.

Syntax:

for (dataType variable : array) {
    // Statements
}

Components:

dataType: Specifies the type of elements.

variable: Stores the current element during each iteration.

array: The array or collection being traversed.

Example

int[] numbers = {10, 20, 30, 40, 50};

for (int num : numbers) {
    System.out.print(num+" ");
}


## 3. Key Learnings

- Understood decision-making in Java.
- Learned different types of conditional statements.
- Practiced evaluating boolean conditions.
- Understood how to control program execution.
- Implemented real-world decision-making examples.

## 4. Conclusion

Conditional statements are fundamental to Java programming because they enable decision-making and control the execution flow of applications.

**Day 03 Status: Completed**