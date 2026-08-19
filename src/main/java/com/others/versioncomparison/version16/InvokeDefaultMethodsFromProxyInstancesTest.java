package com.others.versioncomparison.version16;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class InvokeDefaultMethodsFromProxyInstancesTest {

    @Test
    void invokeMethodOnProxy() {
        Object proxy = Proxy.newProxyInstance(ClassLoader.getSystemClassLoader(), new Class<?>[]{InterfaceDefaultMethod.class},
                (prox, method, args) -> {
                    if (method.isDefault()) {
                        return InvocationHandler.invokeDefault(prox, method, args);
                    }
                    // ...
                    return prox;
                }
        );
        Method method = null;
        try {
            method = proxy.getClass().getMethod("helloMethod");
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
        try {
            assertEquals("world", method.invoke(proxy));
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
}
