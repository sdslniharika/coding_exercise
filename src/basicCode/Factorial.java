package basicCode;

public class Factorial {

    public int fact(int num)
    {
        int fact=1;
        for(int i=1;i<=num;i++)
        {
            fact=fact*i;
        }
        return  fact;
    }

    public static void main(String[] args) {
        Factorial fact=new Factorial();
        System.out.println(fact.fact(5));
    }
}
