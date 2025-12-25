import java.util.Scanner;
class Minimum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.println("Input : ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Array : ");
        for(int i =0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }
        int Min=arr[0];
        for(int i = 0; i<arr.length; i++)
        {
        if (arr[i]<Min) {
            Min=arr[i];
            
        }
        }
        System.out.println("Minimum :" +Min);
    }
    
}
/*
Input : 
3
Array : 
23
0
1
Minimum :0

*/ 
