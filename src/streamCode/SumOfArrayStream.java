package streamCode;

import java.util.Arrays;

public class SumOfArrayStream {
    public static void main(String[] args) {
        int a[]={4,5,6,7};

        int sum=Arrays.stream(a).sum();
        System.out.println(sum);
    }
}
