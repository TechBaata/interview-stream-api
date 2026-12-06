package com.techbaata.streams.advanced;

import java.math.BigInteger;
import java.util.List;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

/**
 * 79. Generate the Fibonacci series using streams.
 * Sample input: 10
 * Expected output: [0, 1, 1, 2, 3, 5, 8, 13, 21, 34]
 * Complexity: O(n) additions; O(n²) bits for the full result.
 * Edge cases: Zero terms gives an empty list; a negative limit is invalid. BigInteger avoids fixed-width overflow.
 */
public final class Q079Fibonacci {
    private Q079Fibonacci() {
    }

    public static void main(String[] args) {
        int input = 10;
        List<BigInteger> result = Stream.iterate(new BigInteger[]{BigInteger.ZERO, BigInteger.ONE}, pair -> new BigInteger[]{pair[1], pair[0].add(pair[1])})
                .limit(input)
                .map(pair -> pair[0])
                .collect(toList());
        System.out.println(result);
    }
}
