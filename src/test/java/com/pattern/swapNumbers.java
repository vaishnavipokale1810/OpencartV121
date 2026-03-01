package com.pattern;

import java.util.Scanner;

public class swapNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Value of a before swap: ");
        int a = sc.nextInt();

        System.out.println("Value of b before swap: ");
        int b = sc.nextInt();

        a =a+b;
        b= a-b;
        a = a-b;


        System.out.println("value of a after swap: "+ a);
        System.out.println("value of b after swap: "+ b);
    }
}