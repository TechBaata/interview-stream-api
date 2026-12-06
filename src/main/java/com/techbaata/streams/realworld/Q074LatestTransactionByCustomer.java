package com.techbaata.streams.realworld;

import com.techbaata.streams.model.Transaction;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.transactions;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.maxBy;

/**
 * 74. Find the most recent transaction of every customer.
 * Sample input: transactions()
 * Expected output: {A=Optional[T3], B=Optional[T4]}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Equal timestamps choose the lexicographically larger ID; failed transactions participate.
 */
public final class Q074LatestTransactionByCustomer {
    private Q074LatestTransactionByCustomer() {
    }

    public static void main(String[] args) {
        List<Transaction> input = transactions();
        Comparator<Transaction> newest = Comparator.comparing(Transaction::getTimestamp).thenComparing(Transaction::getId);
        Map<String, Optional<Transaction>> result = input.stream()
                .collect(groupingBy(Transaction::getCustomerId, LinkedHashMap::new, maxBy(newest)));
        System.out.println(result);
    }
}
