package com.techbaata.streams.flatmap;

import com.techbaata.streams.model.Order;
import com.techbaata.streams.model.OrderItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.orders;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summingLong;

/**
 * 69. Get the total quantity sold for each product.
 * Sample input: orders()
 * Expected output: {K=3, M=1, S=3}
 * Complexity: O(n + m) expected time for n orders and m lines, O(k) space.
 * Edge cases: No sales for a product means no entry. Repeated SKUs are summed.
 */
public final class Q069TotalQuantityByProduct {
    private Q069TotalQuantityByProduct() {
    }

    public static void main(String[] args) {
        List<Order> input = orders();
        Map<String, Long> result = input.stream()
                .flatMap(order -> order.getItems()
                .stream())
                .collect(groupingBy(OrderItem::getProductId, LinkedHashMap::new, summingLong(OrderItem::getQuantity)));
        System.out.println(result);
    }
}
