 package test;

import java.util.Scanner;

public class SumOfDigit {

     
    public static int getSumOfDigits(int num) {
        int sum = 0;

        while(num>0) 
        {
            int rem=num%10;
            sum=sum+rem;
            num=num/10;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a 3-digit number:");
        int num=sc.nextInt();

        int result = getSumOfDigits(num);

        System.out.println("Sum of digits = " + result);
    }
}