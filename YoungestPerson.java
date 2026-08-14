 package test;

import java.util.Scanner;

public class YoungestPerson {

    
    public static void checkYoungest(int ram, int shyam, int ajay) {
        if (ram < shyam && ram < ajay) {
            System.out.println("Ram is the youngest");
        } else if (shyam < ajay) {
            System.out.println("Shyam is the youngest");
        } else {
            System.out.println("Ajay is the youngest");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Ram, Shyam and Ajay age:");
        int ram=sc.nextInt();
        int shyam=sc.nextInt();
        int ajay=sc.nextInt();

        checkYoungest(ram, shyam, ajay);
    }
}