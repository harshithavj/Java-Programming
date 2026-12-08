
# Day 10 - Methods in Java

## Introduction

A method is a block of code that performs a specific task.

Methods help to organize code, improve readability and avoid code repetition.

## 1. Method Syntax

```java
returnType methodName(parameters) {
    // Statements
}
```

- `returnType` - Specifies the type of value returned.
- `methodName` - Name of the method.
- `parameters` - Values received by the method.
- `return` - Used to send a value back.

## 2. Types of Methods

Methods can be classified based on parameters and return values.

### Method Without Parameters and Without Return Value

A method that does not accept parameters and does not return a value.

```java
void display() {
    System.out.println("Welcome to Java");
}
```

### Method With Parameters and Without Return Value

A method that accepts parameters but does not return a value.

```java
void add(int a, int b) {
    System.out.println(a + b);
}
```

### Method Without Parameters and With Return Value

A method that does not accept parameters but returns a value.

```java
int getNumber() {
    return 100;
}
```

### Method With Parameters and With Return Value

A method that accepts parameters and returns a value.

```java
int multiply(int a, int b) {
    return a * b;
}
```

## 3. Calling a Method

A method is executed when it is called.

For an instance method, create an object and use the dot operator to call it.

```java
ClassName obj = new ClassName();
obj.methodName();
```

## 4. Parameters and Arguments

- Parameters are variables declared in the method definition.
- Arguments are actual values passed when calling the method.

Example:

```java
void add(int a, int b) {
    System.out.println(a + b);
}

add(10, 20);
```

Here, `a` and `b` are parameters, while `10` and `20` are arguments.

## Key Learnings

- Understood methods in Java.
- Learned method declaration and calling.
- Practiced methods with and without parameters.
- Learned methods with and without return values.
- Understood the return keyword.
- Learned the difference between parameters and arguments.

## Practical Implementation

Refer to `Day10Methods.java` for the complete Java program demonstrating the different types of methods.
