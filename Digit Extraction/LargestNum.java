import java.util.*;

class LargestNum {

     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter Num : ");
        int num=sc.nextInt();

    int max=0;
    while(num>0){
    int digit=num%10;
    if(digit>max){
        max=digit;
    }
    num=num/10;
 }
 System.out.println("Largest Num : " +max);

    }
}

