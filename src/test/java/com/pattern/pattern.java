package com.pattern;

public class pattern {
    public static void main(String[] args) {


        for (int i =1; i<=3; i++){

            for(int j =2; j>=i; j--){
                System.out.print(" ");
            }
            for (int k =1; k<=(2*i)-1; k++){
                System.out.print("*");
            }
            System.out.println("");

        }
        for (int i =2; i>=1; i--){
            for(int j=1; j>=i-1; j--){
                System.out.print(" ");
            }
            for (int l=1; l<=(2*i)-1; l++){
                System.out.print("*");
            }
            System.out.println(" ");
        }

    }
}
