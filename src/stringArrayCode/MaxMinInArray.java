package stringArrayCode;

public class MaxMinInArray {

    static void MinMax(int arr[])
    {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max)
                max=arr[i];
            if(arr[i]<min)
                min=arr[i];
        }
        System.out.println("Max element is: "+max);
        System.out.println("Min element is: "+min);
    }

    public static void main(String[] args) {
        int arrI[]={5,9,10,16,0,100,99};
        MinMax(arrI);
    }
}
