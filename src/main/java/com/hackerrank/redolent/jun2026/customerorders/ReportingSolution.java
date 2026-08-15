package com.hackerrank.redolent.jun2026.customerorders;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

class ReportingSolution implements IReporting {

    private final List<Order> orders = new ArrayList<>();

    @Override
    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public int totalOrderAmountPerCustomer(int customerId) {
        int totalAmount = 0;
        for (Order order : orders) {
            if (order.customer.id == customerId) {
                totalAmount += order.amount;
            }
        }
        return totalAmount;
    }

    @Override
    public int totalOrderAmountOnDate(Date date) {
        int totalAmount = 0;
        for (Order order : orders) {
            if (isSameDate(order.date, date)) {
                totalAmount += order.amount;
            }
        }
        return totalAmount;
    }

    @Override
    public List<Order> getOrder(int customerId) {
        List<Order> customerOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.customer.id == customerId) {
                customerOrders.add(order);
            }
        }
        return customerOrders;
    }

    // Helper method to check if two dates have the same day, month, and year.
    private boolean isSameDate(Date date1, Date date2) {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal1.setTime(date1);
        cal2.setTime(date2);
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH) &&
                cal1.get(Calendar.DAY_OF_MONTH) == cal2.get(Calendar.DAY_OF_MONTH);
    }

}