package stringArrayCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReverseArray {
    static void reverse(int arr[])
    {
        int i=0;
        int len=arr.length-1;
        int temp=0;
        while(i<len)
        {
            temp=arr[i];
            arr[i]=arr[len];
            arr[len]=temp;
            i++;
            len--;
        }
    }

    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6,9};
        reverse(a);
        System.out.println(Arrays.toString(a));
       

    }
}
