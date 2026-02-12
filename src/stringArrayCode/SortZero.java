package stringArrayCode;

import java.util.Arrays;

public class SortZero {

    public static void sortZero(int arr[])
    {
        int index=0;
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]!=0) {
                int temp=arr[i];
                arr[i]=arr[index];
                arr[index]=temp;
                index++;

            }

        }


    }

    public static void main(String[] args) {
        int zero[]={1,2,0,9,0,6};
        sortZero(zero);
        System.out.println(Arrays.toString(zero));
    }
}
