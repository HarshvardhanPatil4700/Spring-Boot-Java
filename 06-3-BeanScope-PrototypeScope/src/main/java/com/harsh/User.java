package com.harsh;

public class User {
    // State means the current data or values stored inside an object. In Java, an object's state is represented by its instance variables (fields).
    String name;
    int age;
    float marks;
    // These are the states of user
}
/*
1. When to Use Singleton Scope : Use Singleton when you want only one shared object throughout the Spring application. It is usually used for services classes where the states(variables) of entity does not change
Examples:
- UserService – Handles user-related business logic.
- EmployeeService – Handles employee operations.
- DatabaseConfig – Manages database configuration.
Why?
- Saves memory by avoiding unnecessary object creation.
- Suitable for stateless classes.
- Same object can be shared among multiple users and requests.

2. When to Use Prototype Scope : Use Prototype when you need a new object every time the bean is requested from Spring. It is usually used for user classes where the states(variables) of entity changes
Examples:
- ReportGenerator – When each report needs its own independent state.
- ShoppingCart – When each user needs a separate cart object.
- DocumentProcessor – When each processing task needs its own object.
Why?
- Each request gets a separate object.
- Useful when objects maintain individual state.
- Changes in one object do not affect another object.
 */