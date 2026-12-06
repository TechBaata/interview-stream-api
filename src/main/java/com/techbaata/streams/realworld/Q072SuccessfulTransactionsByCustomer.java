package com.techbaata.streams.realworld;

import com.techbaata.streams.model.Transaction;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.transactions;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

/**
 * 72. Group successful transactions by customer and count each group.
 * Sample input: transactions()
 * Expected output: {A=2, B=1}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Customers with zero successful transactions are absent.
 * Alternative: Replace counting() with toList() when transaction details are needed.
 */
public final class Q072SuccessfulTransactionsByCustomer {
    private Q072SuccessfulTransactionsByCustomer() {
    }

    public static void main(String[] args) {
        List<Transaction> input = transactions();
        Map<String, Long> result = input.stream()
                .filter(Transaction::isSuccessful)
                .collect(groupingBy(Transaction::getCustomerId, LinkedHashMap::new, counting()));
        System.out.println(result);
    }
}
