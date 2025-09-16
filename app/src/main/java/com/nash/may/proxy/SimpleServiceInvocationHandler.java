package com.nash.may.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class SimpleServiceInvocationHandler implements InvocationHandler {
    private final SimpleService simpleService;

    public SimpleServiceInvocationHandler(SimpleService simpleService) {
        this.simpleService = simpleService;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("Before method: " + method.getName());
        Object result = method.invoke(simpleService, args);
        System.out.println("After method: " + method.getName());
        return result;
    }

    public static SimpleService getProxyInstance(SimpleService simpleService) {
        return (SimpleService) Proxy.newProxyInstance(
                SimpleService.class.getClassLoader(),
                new Class<?>[]{SimpleService.class},
                new SimpleServiceInvocationHandler(simpleService)
        );
    }
}
