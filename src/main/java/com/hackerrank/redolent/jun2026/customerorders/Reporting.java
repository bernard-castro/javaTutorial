package com.hackerrank.redolent.jun2026.customerorders;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


class Reporting implements IReporting {

    private final List<Order> orders = new ArrayList<>();

    @Override
    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public int totalOrderAmountPerCustomer(int customerId) {
        int total = 0;
        for (Order order : orders) {
            if (order.customer.id == customerId) {
                total += order.amount;
            }
        }
        return total;
    }

    @Override
    public int totalOrderAmountOnDate(Date date) {
        int total = 0;
        for (Order order : orders) {
            if (order.date.equals(date)) {
                total += order.amount;
            }
        }
        return total;
    }

    @Override
    public List<Order> getOrder(int customerId) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.customer.id == customerId) {
                result.add(order);
            }
        }
        return result;
    }

}