package stringArrayCode;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSumUnsortedArray {

    public static int[] twoSumU(int arr[],int target) {

        HashMap<Integer,Integer> hash=new HashMap<>();
        int comp=0;
        for(int i=0;i< arr.length;i++)
        {
             comp=target-arr[i];
             if(hash.containsKey(comp))
             {
                 return new int[]{hash.get(comp),i};
             }
             hash.put(arr[i],i);
        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        int al[]={7, 0, 12, 15,10};
        System.out.println(Arrays.toString(twoSumU(al,17)));
    }
}
