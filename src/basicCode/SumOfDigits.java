package basicCode;

public class SumOfDigits {
    int sum=0;
    public void sumOfDigits(int num)
    {
        while(num>0) {


            int rem = num % 10;
            sum = sum + rem;
            num = num / 10;
        }
        System.out.println(sum);
    }
}
