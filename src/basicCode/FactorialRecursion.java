package basicCode;

public class FactorialRecursion {

    public int factR(int num)
    {
        if(num==0||num==1)
            return 1;
        return num*factR(num-1);


    }
    public static void main(String[] args) {
        FactorialRecursion fact=new FactorialRecursion();
        System.out.println(fact.factR(5));
    }
}
