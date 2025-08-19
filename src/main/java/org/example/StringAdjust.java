package org.example;

public class StringAdjust {
    public static void main(String args[]) {
        StringBuilder sb = new StringBuilder();
        String str = " ";
        int digits = 0;
        int chars = 0;
        if (str == null || str.length() == 0) {
            System.out.println("Please provide a String...");
        }
        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                ++digits;
            } else {
                ++chars;
            }
        }

        if (Math.abs(digits - chars) > 1) {
            for (int j = 0; j < str.length(); ++j) {
                if (Character.isLetter(str.charAt(j))) {
                    sb.append(str.charAt(j));
                }
            }
            for (int i = 0; i < str.length(); ++i) {
                if (Character.isDigit(str.charAt(i))) {
                    sb.append(str.charAt(i));
                }
            }
        } else {
            boolean isDigit = false;
            if ((digits == chars && Character.isDigit(str.charAt(0)))
                    || digits > chars) {
                isDigit = true;
            }
            int i = 0, j = 0;
            while (sb.length() != str.length()) {
                while (i < str.length() && Character.isDigit(str.charAt(i))) {
                    ++i;
                }
                while (j < str.length() && Character.isLetter(str.charAt(j))) {
                    ++j;
                }
                if (isDigit) {
                    sb.append(str.charAt(j++));
                } else {
                    sb.append(str.charAt(i++));
                }
                isDigit = !isDigit;
            }
        }
        System.out.println("The reArranged String is: "+sb.toString());
    }
}
