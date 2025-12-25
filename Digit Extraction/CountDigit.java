
public class CountDigit {
    public static void main(String[] args) {
        int num=1234;
        int count = 0;
      int digit=0;


        while (num > 0) {
            num = num / 10;
            count++;
        }

        System.out.println("Count = " + count);
    }
}