package com.hackerrank.redolent.jun2026.customerorders;

import java.util.Date;
import java.util.List;

public interface IReporting {

    void addOrder(Order order);

    int totalOrderAmountPerCustomer(int customerId);

    int totalOrderAmountOnDate(Date date);

    List<Order> getOrder(int customerId);

}
