import java.util.Scanner;

public class MidNum {
    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);

        System.out.println("Enter Number : ");
        int num=sc.nextInt();
        int rev=0;
        int count=0;
        while(num>9){
            int rem=num%10;
            if(count>0){
                rev=rev*10+rem;
            }
            num=num/10;
            count++;
        }
        int mid = 0;
        while(rev>0){
            int rem=rev%10;
            mid =mid*10+rem;
            rev=rev/10;
        }
      System.out.println(" Outpute : " +mid);

    }
}