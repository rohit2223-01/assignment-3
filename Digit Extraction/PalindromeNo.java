class PalindromeNo {
    public static void main(String[] args) {
        int num = 12321;
        int rev = 0;
        int temp = num;

       while(num>0){
        int digit = num%10;
        rev=rev*10+digit;
        num=num/10;
        }
        if(temp==rev){
            System.out.println("its is palindrom no ");
        }
        else{
            System.out.println("it is not a palindrome no ");
        }
    }
    
}

