package com.pattern;

import java.util.Scanner;

public class findVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String including some Vowels: ");
        String st = sc.nextLine();
        for (int i =0; i<=st.length(); i++){
            char ch = Character.toLowerCase(st.charAt(i));

            if(ch == 'a' || ch =='e' || ch =='i' || ch=='o' || ch =='u'){
                System.out.println(ch);
            }
        }


    }
}
