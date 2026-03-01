package com.pattern;

public class greatestNumber {
    public static void main(String[] args) {

        int[] array = {2,4,2,0,9,88};
        int min =array[0];
        for (int i=1; i< array.length; i++){

            if (array[i] < min){
                min = array[i];
            }
        }
        System.out.println("smallest number: " + min);

    }


}

