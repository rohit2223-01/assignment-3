 import java.util.*;

 class LargestNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input: ");
        int n=sc.nextInt();
        int [] arr= new int[n];
        System.out.println("array; ");
        for(int i=0; i<arr.length; i++ ){
            arr[i]=sc.nextInt();
        }
        
        int max=arr[0];
        for(int i = 1; i<arr.length ;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println("Output :" +max);
    }
    
}
/*
Input: 
3
array; 
34
54
100
Output :100




*/ 
 
