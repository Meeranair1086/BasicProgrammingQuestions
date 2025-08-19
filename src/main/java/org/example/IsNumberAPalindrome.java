package org.example;

import java.util.Scanner;

public class IsNumberAPalindrome {
    public static void main(String[] args) {
            int x;
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a number: ");
            x = sc.nextInt();
            int rev = 0;
            int temp = x;
            while (x > 0) {
                int r = x % 10;
                System.out.println("The value of x is "+x);
                x /= 10; // This is also x = x/10
                rev = (rev * 10) + r;
            }
            if (rev == temp) {
                System.out.println(temp+ " is a palindrome");
            } else {
                System.out.println(temp+ " is not a palindrome");
            }
        }
    }

