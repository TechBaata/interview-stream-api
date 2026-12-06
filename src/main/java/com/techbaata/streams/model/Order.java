package com.techbaata.streams.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Order {
    private final List<OrderItem> items;

    public Order(List<OrderItem> items) {
        this.items = Collections.unmodifiableList(new ArrayList<>(items));
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
