package stringArrayCode;

public class LinearSearch {

    static String linearSearch(int arr[],int element)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==element)
                return "Found";

        }
        return "Not found";
    }

    public static void main(String[] args) {
        int a[]={4,6,0,10,99,8,7};
        System.out.println(linearSearch(a,100));
        System.out.println(linearSearch(a,6));
    }
}
