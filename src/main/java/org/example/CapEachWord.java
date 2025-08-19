package org.example;

public class CapEachWord {
    public static void main(String args[]) {

        String s = "Hello ";
        s = s.concat("world");
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");
        System.out.println("String buffer = "+sb);
        System.out.println(s);
        String str = "how can mirrors be real if our eyes aren't real";

        char[] CharWord;
        String[] words = str.split("\\s+");
        StringBuilder strNew = new StringBuilder();
        for(int i =0;i<words.length;i++) {
            words[i] = words[i].substring(0,1).toUpperCase().concat(words[i].substring(1));
            strNew.append(words[i] + " ");

            System.out.println(words[i]);
        }
        System.out.println(strNew);

    }
}
