package stringArrayCode;

import java.util.Arrays;

public class TwoSumSortedArray {

    public static int[] twoSum(int arr[],int target) {
      //  ArrayList<Integer> index = new ArrayList<>();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
           int sum= arr[left]+arr[right];
            if (sum == target) {
                return new int[]{left,right};
            } else if (sum < target) {
                left++;

            } else {

                right--;
            }

        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        int al[]={2, 7, 11, 15};
        int[] index2=twoSum(al,9);
        System.out.println(Arrays.toString(index2));
    }

}
