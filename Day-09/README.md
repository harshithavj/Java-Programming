
# Day 09 - Classes and Objects in Java

## Introduction

Classes and Objects are fundamental concepts in Java and are the building blocks of Object-Oriented Programming (OOP).

## 1. Class

A class is a blueprint or template used to create objects.

It defines the properties (variables) and behaviours (methods) of objects.

**Syntax:**
```java
class ClassName {
    // Variables
    // Methods
}
```

## 2. Object

An object is an instance of a class.

It represents a real-world entity and contains its own values for the variables defined in the class.

**Example:**

If Student is a class, student1 and student2 can be its objects.

## 3. Creating an Object

Objects are created using the `new` keyword.

**Syntax:**
```java
ClassName objectName = new ClassName();
```

- `ClassName` - Name of the class.
- `objectName` - Reference variable.
- `new` - Keyword used to create an object.
- `ClassName()` - Calls the constructor.

## 4. Instance Variables

Variables declared inside a class but outside methods are called instance variables.

Each object has its own copy of instance variables.

**Example:**
```java
class Student {
    String name;
    int age;
}
```

## 5. Accessing Object Variables

The dot (`.`) operator is used to access and update the variables of an object.

**Syntax:**
```java
objectName.variableName;
```

**Example:**
```java
student1.name = "Rahul";
student1.age = 20;
```

## 6. Class vs Object

| Class | Object |
|---|---|
| Blueprint or template | Instance of a class |
| Logical entity | Runtime entity |
| Defines variables and methods | Uses variables and methods |
| Example: Student | Example: student1 |

## Key Learnings

- Understood classes and objects in Java.
- Learned how to create objects using the `new` keyword.
- Understood instance variables.
- Learned how to access and update object variables.
- Understood the difference between a class and an object.


