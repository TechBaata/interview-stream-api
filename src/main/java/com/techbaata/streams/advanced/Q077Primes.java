package com.techbaata.streams.advanced;

import java.util.List;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.toList;

/**
 * 77. Find prime numbers between 1 and 100.
 * Sample input: 100
 * Expected output: [2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97]
 * Complexity: O(n sqrt(n)) upper bound time, O(result size) space.
 * Edge cases: 1 is neither prime nor composite. 2 has no trial divisors.
 * Alternative: For a large contiguous range, consider the sieve of Eratosthenes.
 */
public final class Q077Primes {
    private Q077Primes() {
    }

    public static void main(String[] args) {
        int input = 100;
        List<Integer> result = IntStream.rangeClosed(2, input)
                .filter(n -> IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(d -> n % d == 0))
                .boxed()
                .collect(toList());
        System.out.println(result);
    }
}
