package basicCode;

public class PrimeNum {

    static boolean primeNum(int num)
    {

        if(num<2)
        {
            return false;
        }
        for(int i=2;i<num/2;i++)
        {
            if(num%i==0)
                return false;

        }
        return true;

    }

    public static void main(String[] args) {
        System.out.println(primeNum(97));
    }
}
