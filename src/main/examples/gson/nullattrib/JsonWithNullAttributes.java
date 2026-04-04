package gson.nullattrib;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;


public class JsonWithNullAttributes {

    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().serializeNulls().create();

        Connection connection = new Connection();
        Order order = new Order();
        Account account = new Account();
        order.setAccount(account);
        connection.setOrder(order);

        String myJson = gson.toJson(connection);
        System.out.println("myJson\n" + myJson);
    }

}

