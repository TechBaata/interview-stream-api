package com.techbaata.streams.flatmap;

import com.techbaata.streams.model.Order;
import com.techbaata.streams.model.OrderItem;
import java.util.List;

import static com.techbaata.streams.model.Samples.orders;
import static java.util.stream.Collectors.toList;

/**
 * 68. Extract unique products from multiple orders.
 * Sample input: orders()
 * Expected output: [Keyboard, Mouse, Monitor]
 * Complexity: O(n + m) expected time for n orders and m lines, O(k) space.
 * Edge cases: Deduplicates by display name; use product ID if names are not unique.
 */
public final class Q068UniqueOrderProducts {
    private Q068UniqueOrderProducts() {
    }

    public static void main(String[] args) {
        List<Order> input = orders();
        List<String> result = input.stream()
                .flatMap(order -> order.getItems()
                .stream())
                .map(OrderItem::getProductName)
                .distinct()
                .collect(toList());
        System.out.println(result);
    }
}
