 package test;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray  {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter size of Array:");
        int size=sc.nextInt();

        int arr1[]=new int[size];
        int arr2[]=new int[size];

        System.out.println("Enter " +size+" numbers:");
        for (int i=0; i<arr1.length;i++) {
            arr1[i]=sc.nextInt();
        }

        System.out.println("Before: "+Arrays.toString(arr1));

         
        reverseArray(arr1, arr2);

        System.out.println("After:  "+Arrays.toString(arr2));
    }

   
    private static void reverseArray(int[]arr1, int[] arr2) {
        int index = 0;
        
        
        for (int i=arr1.length-1;i>=0;i--) {
            arr2[index]=arr1[i];
            index++;
        }
    }
}