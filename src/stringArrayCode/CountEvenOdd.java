package stringArrayCode;

public class CountEvenOdd {
    static void countEvenOdd(int arr[])
    {
        int evenC=0;
        int oddC=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2==0)
                evenC++;
            else
                oddC++;
        }
        System.out.println("Even count is: "+evenC );
        System.out.println("Odd count is: "+oddC);

    }

    public static void main(String[] args) {
        int a[]={2,4,6,8};
        countEvenOdd(a);
    }
}
