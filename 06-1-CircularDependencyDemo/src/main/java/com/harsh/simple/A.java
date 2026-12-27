package com.harsh.simple;

public class A {
    private B b;

    public A() {
        // this.b = b; to resolve Error 1:
        System.out.println("A created");
        this.b = new B();
    }
}
