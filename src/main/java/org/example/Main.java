package org.example;

import org.example.genericsexample.Box;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {


        //Using a generic:
        Box<Integer> intBox = new Box<>();
        intBox.set(123);
        System.out.println("Integer value: " + intBox.get());
        // Box of String
        Box<String> strBox = new Box<>();
        strBox.set("Hello Generics");
        System.out.println("String value: " + strBox.get());
        // Box of Double
        Box<Double> dblBox = new Box<>();
        dblBox.set(45.67);
        System.out.println("Double value: " + dblBox.get());



    }
}