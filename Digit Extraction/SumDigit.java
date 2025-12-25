
 class SumDigit {
    public static void main(String[] args) {
        
        int num = 12345;
        int add= 0;

        while (num > 0) {
            int digit=num%10;
            add = add+ digit;  
            num = num / 10;         
        }

        System.out.println("Sum of numbers  = " + add);
    }
}

