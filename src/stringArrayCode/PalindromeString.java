package stringArrayCode;

public class PalindromeString {

    static boolean palindrome(String s)
    {
        int i=0;
        int n=s.length()-1;

        while(i<n)
        {
            if(s.charAt(i)!=s.charAt(n))
                return false;
            i++;
            n--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(palindrome("aba"));
    }
}
