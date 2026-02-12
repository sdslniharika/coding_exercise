package basicCode;

import java.util.Scanner;

public class PalindromeNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReverseNum rev=new ReverseNum();
        int num= sc.nextInt();
        int reverse=rev.reverse(num);
        if(reverse==num)
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not palindrome");
        }
    }
}
