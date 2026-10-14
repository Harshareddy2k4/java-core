package com.casestudy;
class Singleton {
    private static Singleton obj;
    private Singleton() {
        System.out.println("Object created");
    }
    public static Singleton getInstance() {

        if (obj == null) {
            obj = new Singleton();
        }

        return obj;
    }
}

public class Main {
    public static void main(String[] args) {

        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        System.out.println(s1 == s2);
    }
}