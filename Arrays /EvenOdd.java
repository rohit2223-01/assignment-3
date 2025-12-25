
import java.util.Scanner;
class EvenOdd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.println("Input : ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Array : ");
        for(int i =0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }
        int Evencount=0;
        int Oddcount=0;

    for(int i =0; i<arr.length;i++){
        if(arr[i]%2==0){
            Evencount++;
        }
        else{
            Oddcount++;
        
        }
    }
    System.out.println("Even : "+Evencount );
    System.out.print("Odd :" +Oddcount);
    }
}
/* 
Input : 
5
Array : 
1 2 3 4 5
Even : 2
Odd :3%      

*/