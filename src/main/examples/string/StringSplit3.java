package string;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

import org.apache.commons.beanutils.PropertyUtilsBean;

public class StringSplit3 {

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Bernard";
        Address add = new Address();
        add.street = "Stoneridge Mall Road";
        add.city = "Pleasanton";
        add.zipCode = "94566";
        add.country = "United States";
        emp.address = add;
        String string = "employee.address.city";
        String[] keys = string.split("\\.");
        for (int i = 0; i < keys.length; i++) {
            System.out.println(keys[i]);
        }
        Map map = null;
        try {
            PropertyUtilsBean b = new PropertyUtilsBean();
            map = b.describe(emp);
        } catch (IllegalAccessException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (NoSuchMethodException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println(map);

        Class<?> clazz = emp.getClass();
        Field field = null;
        Object fieldValue = null;
        try {
            field = clazz.getField("name");
            fieldValue = field.get(emp);
            System.out.println(field.toString());
            System.out.println(fieldValue);
            field = clazz.getField("address");
            fieldValue = field.get(emp);
            System.out.println(field.toString());
            System.out.println(fieldValue);
            clazz = field.getType();
            field = clazz.getField("zipCode");
            fieldValue = field.get(emp.address);
            System.out.println(field.toString());
            System.out.println(fieldValue);
        } catch (SecurityException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (NoSuchFieldException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } //Note, this can throw an exception if the field doesn't exist.
        catch (IllegalArgumentException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}

class Employee {

    public String name;
    public Address address;

}

class Address {

    public String street;
    public String city;
    public String zipCode;
    public String country;

}