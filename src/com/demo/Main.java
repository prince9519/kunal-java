package com.demo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Scanner input = new Scanner(System.in);
        Primitives pr = new Primitives();
        System.out.println(pr.sum(input.nextInt(), input.nextInt()));
        System.out.println(input.nextInt());
        System.out.println(input.nextInt());
        System.out.println(input.nextInt());


    }
}