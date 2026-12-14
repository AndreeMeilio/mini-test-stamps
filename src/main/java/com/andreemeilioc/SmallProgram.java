package com.andreemeilioc;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class SmallProgram {
    public static void main(String[] args) {
        final List<Integer> initialNumber = new ArrayList<>();
        for (int number = 1; number <= 100; number++) initialNumber.add(number);

        List<Object> filterAndMappedNumber = initialNumber
                .reversed()
                .stream().filter(number -> {
                    if (number.equals(1)) return true;

                    return IntStream.rangeClosed(2, (int) Math.sqrt(number)).anyMatch(rangeNumber -> number % rangeNumber == 0);
                })
                .<Object>map(number -> {
                    if ((number % 3 == 0) && (number % 5 == 0)) return "FooBar";

                    if (number % 3 == 0) return "Foo";
                    else if (number % 5 == 0) return "Bar";
                    else return number;
                }).toList();

        for (Object result: filterAndMappedNumber.stream().toList()) {
            System.out.print(result + ", ");
        }

        System.out.println("%");
    }
}