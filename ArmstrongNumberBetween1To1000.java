 package test;

public class ArmstrongNumberBetween1To1000 {

   
    public static boolean isArmstrong(int num) {
        int temp=num;
        int sum=0;

        while (num>0) {
            int rem=num%10;
            sum=sum+(rem*rem*rem);
            num=num/10;
        }

        if (temp==sum) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 to 1000 = :");

        for (int i=1;i<=1000;i++) {
            if (isArmstrong(i)) {
                System.out.println(i);
            }
        }
    }
}