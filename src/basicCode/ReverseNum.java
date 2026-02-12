package basicCode;

public class ReverseNum {
    int rev=0;
    public int reverse(int num) {
        while (num > 0) {
            int rem = num % 10;
            rev = rev * 10 + rem;
            num = num / 10;
        }
        /*System.out.println("num :" + rev);*/
        return rev;
    }
}
