package com.techbaata.streams.advanced;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.toList;

/**
 * 96. Find the top three numbers without sorting the whole input.
 * Sample input: numbers()
 * Expected output: [60, 50, 40]
 * Complexity: O(n log(k + 1) + k log k) time, O(k) space.
 * Edge cases: Counts duplicates as separate positions. Keep the heap local and the mutation sequential.
 * Alternative: For distinct top K, use a bounded TreeSet or define duplicate handling before ranking.
 */
public final class Q096TopKWithHeap {
    private Q096TopKWithHeap() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        int k = 3;
        PriorityQueue<Integer> top = new PriorityQueue<>();
        input.stream().sequential().forEach(n -> {
            top.offer(n);
            if (top.size() > k) {
                top.poll();
            }
        });
        List<Integer> result = top.stream()
                .sorted(Comparator.reverseOrder())
                .collect(toList());
        System.out.println(result);
    }
}
