import java.util.*;
class FrequencyArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.println("Input : ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Array : ");
        for(int i =0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }
        
       System.out.println("Enter Element to Count:");
        int element = sc.nextInt();

        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == element){
                count++;
            }
        }

        System.out.println("Output: " + count);
    }
}
    /*
    Input : 
5    
Array : 
1 2 2 3 2
Enter Element to Count:
2
Output: 3
    
    */


