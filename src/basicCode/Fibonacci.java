package basicCode;

public class Fibonacci {


    static void fib(int term)
    {
        int a=0;
        int b=1;

        for(int i=1;i<=term;i++)
        {
            System.out.print(a+",");
            int fib=a+b;
            a=b;
            b=fib;

        }

    }

    public static void main(String[] args) {
        fib(8);
    }

}
