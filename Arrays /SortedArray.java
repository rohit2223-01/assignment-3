 import java.util.*;
class SortedArray {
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
           for (int i = 0; i < arr.length -1; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }

}
/*
Input : 
4
Array : 
5 2 8 1
[1, 2, 5, 8]

*/