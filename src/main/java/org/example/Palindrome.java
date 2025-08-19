package org.example;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        String str;
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:");
        str = sc.nextLine();

        String reversedString = "";
        for(int i = str.length();i>0;i--){
             reversedString = reversedString + str.charAt(i - 1);
            }
        System.out.println("Reversed String is :" +reversedString);
        if (str.equals(reversedString)){
            System.out.println(str+" is a Palindrome");
        } else{
            System.out.println(str+" is Not a Palindrome");
        }

        }

    }
