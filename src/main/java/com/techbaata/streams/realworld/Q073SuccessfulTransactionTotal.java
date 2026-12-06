package com.techbaata.streams.realworld;

import com.techbaata.streams.model.Transaction;
import java.math.BigDecimal;
import java.util.List;

import static com.techbaata.streams.model.Samples.transactions;

/**
 * 73. Calculate total successful transaction amount using BigDecimal.
 * Sample input: transactions()
 * Expected output: 35.50
 * Complexity: O(n) additions with cost dependent on precision.
 * Edge cases: Empty result is zero. Amounts must share a currency and come from decimal strings.
 */
public final class Q073SuccessfulTransactionTotal {
    private Q073SuccessfulTransactionTotal() {
    }

    public static void main(String[] args) {
        List<Transaction> input = transactions();
        BigDecimal result = input.stream()
                .filter(Transaction::isSuccessful)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println(result);
    }
}
