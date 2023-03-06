package com.java.versioncomparison.version10;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class TypeInferenceEx {

    String message = "Good bye, Java 9";
    Map<Integer, String> map = new HashMap<>();
    @Test
    public void whenVarInitWithString_thenGetStringTypeVar() {
        var message = "Hello, Java 10";
        assertTrue(message instanceof String);
        var idToNameMap = new HashMap<Integer, String>();

        // int
        var x = 100;
        // double
        var y = 1.90;
        // char
        var z = 'a';
        // string
        var p = "tanu";
        // boolean
        var q = false;
        // type inference is used in var keyword in which it
        // automatically detects the datatype of a variable
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(p);
        System.out.println(q);

        // Not advisable

        /*
           less readable
           var result = this.process();
         */

        /*
          streams with long pipeline
          var x = emp.getProjects.stream()
              .findFirst()
              .map(String::length)
              .orElse(0);
         */

        /*
           diamond operator
           var empList = new ArrayList<>();
           empList will be ArrayList<Object>
           should be
           var empList = new ArrayList<Employee>();
         */
    }

    /*
        Using var with non-denotable types could cause unexpected error.
        For example, if we use var with the anonymous class instance:
     */
    @Test
    public void whenVarInitWithAnonymous_thenGetAnonymousType() {
        var obj = new Object() {};
        assertFalse(obj.getClass().equals(Object.class));
        // obj = new Object(); // error: Object cannot be converted to <anonymous Object>
    }
}
