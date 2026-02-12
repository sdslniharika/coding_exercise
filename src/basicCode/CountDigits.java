package basicCode;

public class CountDigits {


    public  int countDigits(int num)
    {
            int digit=0;
            while (num>0)
            {
                num=num/10;
                digit++;
            }
            return digit;
    }

    public static void main(String[] args) {

        CountDigits cd=new CountDigits();
        int nd=cd.countDigits(190647930);
        System.out.println(nd);
    }

}
