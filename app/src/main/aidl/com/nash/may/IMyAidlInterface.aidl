// IMyAidlInterface.aidl
package com.nash.may;

// Declare any non-default types here with import statements

interface IMyAidlInterface {
    /**
     * Demonstrates some basic types that you can use as parameters
     * and return values in AIDL.
     */
     // 给此方法加入序号，便于区分方法
     int add(int a, int b) ;

     long subtract(long a, long b) ;

     boolean multiply(boolean a, boolean b) ;

     float divide(float a, float b) ;

     double modulus(double a, double b) ;

     String concatenate(String a, String b) ;

     // 给此方法加入序号，便于区分方法
     void print(String message) ;


}