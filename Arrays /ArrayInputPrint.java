import java.util.*;

class ArrayInputPrint {
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Lenght of Arrays");
        int n = sc.nextInt();

        int [] array = new int[n];
        System.out.println("Enter Array Elements ");
         for(int i=0;i<array.length; i++){
            array[i]=sc.nextInt();
         }
         
         for( int i=0; i<array.length; i++){
            System.out.print(array[i]+ " ");
         }
        
    }
}
/*
Enter Lenght of Arrays
3
Enter Array Elements 
2
3
4
2 3 4 %  



*/
