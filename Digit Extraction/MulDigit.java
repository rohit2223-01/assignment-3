
 class MulDigit {
    public static void main(String[] args) {
    
        int num = 234;
        int mul = 1;

        while (num > 0) {
            int digit=num%10;
            mul = mul * digit;  
            num = num / 10;         
        }

        System.out.println("product of numbers  = " + mul);
    }
}

