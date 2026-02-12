package streamCode;

import java.util.List;

import static java.util.stream.Collectors.toList;

public class EvenNumStream {
    public static void main(String[] args) {
        List<Integer> num = List.of(1, 2, 3, 4, 5, 6, 7, 8, 10, 12, 12, 12);

        //filter even numbers
        List<Integer> even = num.stream().filter(n -> n % 2 == 0).collect(toList());

        System.out.println(even);

        //sum of list elements
        int sum = num.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        //count elements which are greater than 10
        long c = num.stream().filter(n -> n > 10).count();
        System.out.println(c);

        //remove duplicate
        List<Integer> dupList = num.stream().distinct().toList();
        System.out.println(dupList);


    }
}
