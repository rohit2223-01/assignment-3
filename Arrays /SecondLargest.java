 import java.util.*;
class SecondLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.println("Input : ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Array : ");
        for(int i =0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }
        
        int temp=0;
        for(int i = 0; i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
           temp=arr[i];
           arr[i]=arr[j];
           arr[j]=temp;
            }
        }
        }
        System.out.println("Second Largest :"+arr[arr.length-2]);
    }
}
/*
Input : 
4
Array : 
2
3
1
4
Second Largest :3

*/