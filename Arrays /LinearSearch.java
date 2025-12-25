 import java.util.Scanner;
class LinearSearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.println("Input : ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Array : ");
        for(int i =0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        } 
        boolean Found=false;
        for(int i =0;i<arr.length; i++){
            if(arr[i]==30){
                Found=true;
                break;
            }
        }
     
        if (Found) {
               System.out.println("output : Found");
        } else {
            System.out.println("Output : Not Found");
            
        }

    }
}
/*
Input : 
4
Array : 
10 20 30 40
output : Found


*/
