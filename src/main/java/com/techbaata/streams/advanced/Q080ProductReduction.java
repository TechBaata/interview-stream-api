package com.techbaata.streams.advanced;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

/**
 * 80. Find the product of all numbers using reduce.
 * Sample input: Arrays.asList(1, 2, 3, 4)
 * Expected output: 24
 * Complexity: O(n) multiplications; cost depends on operand bit lengths.
 * Edge cases: The empty product is 1; zero factors make the result zero.
 */
public final class Q080ProductReduction {
    private Q080ProductReduction() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 3, 4);
        BigInteger result = input.stream()
                .map(n -> BigInteger.valueOf(n))
                .reduce(BigInteger.ONE, BigInteger::multiply);
        System.out.println(result);
    }
}
