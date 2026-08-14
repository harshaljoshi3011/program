 package test;

import java.util.Scanner;

public class PalindromeString {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String:");
        String str=sc.nextLine();             

        String ans=reverse(str);             

   
        if (str.equalsIgnoreCase(ans)) {
            System.out.println(str+" is Palindrome");
        } else {
            System.out.println(str+" is NOT Palindrome");
        }
    }

     
    public static String reverse(String str) {
        String rev="";

        
        for (int i=str.length()-1;i>=0;i--) {
            rev=rev+str.charAt(i);
        }

        return rev;
    }
}