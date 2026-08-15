package com.others.callable;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class CallableStatementEx {

    static void main(String[] args) throws Exception {
        Class.forName("callable.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection(
                "jdbc:callable:thin:@localhost:1521:xe", "system", "callable");

        CallableStatement stmt = con.prepareCall("{call insertR(?,?)}");
        stmt.setInt(1, 1011);
        stmt.setString(2, "Amit");
        stmt.execute();

        System.out.println("success");
    }

}
