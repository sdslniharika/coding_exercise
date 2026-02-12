package streamCode;

import java.util.List;

public class UpperCaseStream {

    public static void main(String[] args) {
        List<String> names = List.of("java", "spring", "docker");

        List<String> namesUp=  names.stream().map(String::toUpperCase).toList();

        System.out.println(namesUp);



    }
}
