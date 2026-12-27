package com.harsh;

// In some cases, objects cannot be handled by Spring directly using @Component annotation :-
// CASE 1: we cannot annotate User class with @Component bcoz Creating Bean is complicated as Spring cannot resolve values (this file)
// CASE 2: we cannot create and make Spring handle he objects of classes from external library as they cant be annotated with @Component as it is bytecode(read-only file) -> refer CartService.class


public class User { // Spring is unable to create the User Bean because it cannot resolve the values required by the constructor parameters (String name and int age)
    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
