package com.techbaata.streams.advanced;

import java.math.BigInteger;
import java.util.stream.IntStream;

/**
 * 81. Find the factorial of a number.
 * Sample input: 5
 * Expected output: 120
 * Complexity: O(n) multiplications; cost depends on operand bit lengths.
 * Edge cases: 0! is 1. Negative inputs are rejected.
 */
public final class Q081Factorial {
    private Q081Factorial() {
    }

    public static void main(String[] args) {
        int input = 5;
        if (input < 0) { throw new IllegalArgumentException("Negative factorial"); }
        BigInteger result = IntStream.rangeClosed(1, input)
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ONE, BigInteger::multiply);
        System.out.println(result);
    }
}
