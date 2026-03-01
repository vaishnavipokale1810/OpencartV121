package com.pattern;

import java.util.*;

public class HashMapTutorial {


    /*
    1) List - sequence of objects
       syntax->     List<String> listOfString = new ArrayList<>();

    2) Map - a group of key-value pair  eg - Phonebook, Book's index page.
        syntax -> Map<String, Integer> map = new HashMap<>();

    3) Set - a group of objects where all the objects are unique- no duplicate elements/object
    */

    public static void main(String[] args) {
//        String a = "Happy New year";
//        char[] charArray = a.toCharArray();
//        Map<Character, Integer> map = new HashMap<>();
//
//        // [H, a, a, p, p ----]
//        for(int i=0; i<charArray.length; i++){
//            char ch = charArray[i];
//            if(map.containsKey(ch)){
//                Integer val = map.get(ch);
//                map.put(ch, val+1);
//            }else{
//                map.put(ch, 1);
//            }
//        }
//
//        for(Map.Entry<Character, Integer> e : map.entrySet()){
//            if(e.getValue() > 1){
//                System.out.println(e.getKey());
//            }
//        }

        Set<Character> set = new HashSet<>();
        String a = "Happy New year";
        char[] charArray = a.toCharArray();
        for(char c : charArray){
            set.add(c);
        }

        String result = "";
        for(Character c : set){
            result = result+c;
        }

        System.out.println(result);

    }

}
