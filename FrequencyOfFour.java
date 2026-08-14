 package test;

import java.util.Scanner;

public class FrequencyOfFour {

     
    public static int countFour(int[] arr) {
        int count=0;
        
      
        for (int num:arr) {
            if (num==4) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args)
    
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("Enter elements:");
        for (int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }

        System.out.println("Frequency of 4: " + countFour(arr));
    }
}