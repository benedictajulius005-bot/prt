package com.example;

public class Main {
    public static void main(String[] args) {
       System.out.println(methodA() + methodC() + methodB());
    }

    public static String methodA() {
        return "Hello, ";
    }

    public static String methodB() {
        return "Benedicta!";
    }

    public static String methodC() {
        return "Nnakwana ";
    }
}
