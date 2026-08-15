package com.hackerrank.redolent.jun2026.customerorders;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Solution {
    static void main(String[] args) throws IOException, ParseException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter textWriter = new PrintWriter(System.out);

        List<Customer> customers = new ArrayList<>();
        IReporting reporting = new Reporting();

        int cCount = Integer.parseInt(br.readLine().trim());
        for (int i = 1; i <= cCount; i++) {
            String[] a = br.readLine().trim().split(" ");
            Customer e = new Customer();
            e.id = Integer.parseInt(a[0]);
            e.name = a[1];
            customers.add(e);
        }
        int oCount = Integer.parseInt(br.readLine().trim());
        SimpleDateFormat dateFormat = new SimpleDateFormat("M/d/yyyy");
        for (int i = 1; i <= oCount; i++) {
            String[] a = br.readLine().trim().split(" ");
            int customerId = Integer.parseInt(a[0]);
            Customer customer = null;
            for (Customer c : customers) {
                if (c.id == customerId) {
                    customer = c;
                    break;
                }
            }
            if (customer != null) {
                Order e = new Order();
                e.customer = customer;
                e.amount = Integer.parseInt(a[1]);
                e.date = dateFormat.parse(a[2]);
                reporting.addOrder(e);
            }
        }
        String b = br.readLine().trim();
        Date date = dateFormat.parse(b);
        int totalOrderAmountOnDate = reporting.totalOrderAmountOnDate(date);
        textWriter.println(b + ":" + totalOrderAmountOnDate);
        for (Customer c : customers) {
            int totalOrderAmount = reporting.totalOrderAmountPerCustomer(c.id);
            textWriter.println(c.name + ":" + totalOrderAmount);
        }
        textWriter.flush();
        textWriter.close();
    }
}