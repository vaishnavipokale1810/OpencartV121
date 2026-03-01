package com.pattern;

import java.util.Scanner;

public class pattern2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of rows: ");
        int n = scanner.nextInt();
        for (int i =1; i<=n; i++){

            for(int j =1; j<=n-i; j++){
                System.out.print(" ");
            }
            for (int k =1; k<=(2*i)-1; k++){
                System.out.print("*");
            }
            System.out.println("");

        }
        for (int i =n-1; i>=1; i--){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for (int l=1; l<=(2*i)-1; l++){
                System.out.print("9");
            }
            System.out.println(" ");
        }

    }

}
