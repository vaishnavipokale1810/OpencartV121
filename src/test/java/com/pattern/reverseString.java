package com.pattern;

import java.util.Scanner;

public class reverseString {

    public static void main(String[] args) {
        int a =40;
        int b = 2;
        System.out.println(a%b);

        Scanner scanner = new Scanner(System.in);
        System.out.println("enter any string");
        String string = scanner.nextLine();
        String rev = " ";
        for (int i =string.length()-1; i>=0; i--){
            rev=rev +string.charAt(i);
        }
        System.out.println(rev);
    }
}
