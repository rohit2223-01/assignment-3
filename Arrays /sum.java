 import java.util.Scanner;
class sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.println("Input : ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Array : ");
        for(int i =0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }
        int sum=0;
        for(int i =0; i<arr.length; i++){
            sum=arr[i]+sum;
        }
        System.out.println("Sum : "+sum);
    }
}
/*
rohit@rohits-MacBook-Air Arrays  % java sum       
Input : 
4 
Array : 
23
21
22
20
Sum : 86
rohit@rohits-MacBook-Air Arrays  % 



*/
 
