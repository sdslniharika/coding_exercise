package stringArrayCode;

import java.util.HashMap;

public class LongestNonRepeatSubString {

    public static int charLength(String s)
    {

        int left=0,max=0;
        HashMap<Character,Integer> hash=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(hash.containsKey(c)) {
                left = Math.max(left, hash.get(c) + 1);

            }

            hash.put(c,i);
            max=Math.max(max,i-left+1);

        }
        return max;
    }

    public static void main(String[] args) {
        int n=charLength("niharika");
        System.out.println(n);
    }
}
