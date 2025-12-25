import java.util.Scanner;
class Reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.println("Input : ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Array : ");
        for(int i =0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        } 

        for(int i=arr.length-1; i>=0;i-- )
        {
          System.out.print(arr[i]+ " ");
        }
    
    }
}
/*
Input : 
5
Array : 
1 2 3 4 5
5 4 3 2 1


*/
