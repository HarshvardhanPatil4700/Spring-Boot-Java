package com.harsh.simple;

public class B {
    private A a;

    public B() {
        // this.a = a; to resolve Error 1:
        System.out.println("B created");
        this.a = new A();
    }
}
