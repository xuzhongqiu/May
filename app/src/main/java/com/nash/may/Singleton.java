package com.nash.may;

import android.util.SparseArray;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import okhttp3.internal.platform.Platform;

public class Singleton {
    public static String TAG = "Singleton";
    private static Singleton instance = new Singleton();

    private SparseArray<String> mArray;

    private Singleton() {
        System.out.println("Singleton constructor called" + System.nanoTime());
        mArray = new SparseArray<>();
    }

    public static Singleton getInstance() {
        return instance;
    }

    public final void doSomething() {
        System.out.println("Singleton doSomething called");

        final List<String> strings = Collections.synchronizedList(new LinkedList<>());
    }
}
