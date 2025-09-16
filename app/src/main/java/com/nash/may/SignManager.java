package com.nash.may;

import com.nash.may.proxy.SimpleService;
import com.nash.may.proxy.SimpleServiceImpl;
import com.nash.may.proxy.SimpleServiceInvocationHandler;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SignManager {

    public static String getSign(String account, String token, String timestamp) {
        String appSign = getAppSign();
        if (appSign == null) {
            return "wtf";
        }
        String result = "";
        try {
            // 获取应用签名的大写MD5值
            String appsignMd5result = toUpperCase(md5(appSign));

            // 拼接字符串
            String encrypt = appsignMd5result + account + token + timestamp;

            // 计算拼接后的字符串的MD5值并转大写
            result = toUpperCase(md5(encrypt));
        } catch (Exception e) {
            Logger.getLogger(SignManager.class.getName()).log(Level.SEVERE, null, e);
            result = "wtf";
        }
        return result;
    }

    private static String getAppSign() {
        try {
            // 获取应用签名（这里假设有一个类 LogShutDown ，里面有一个静态方法 getAppSign）
            // 在实际项目中，需要替换为真实的类和方法
            Class<?> logShutDownClass = Class.forName("cn.thecover.lib.common.utils.LogShutDown");
            java.lang.reflect.Method getAppSignMethod = logShutDownClass.getDeclaredMethod("getAppSign");
            Object appSignObj = getAppSignMethod.invoke(null);
            if (appSignObj instanceof String) {
                return (String) appSignObj;
            }
        } catch (Exception e) {
            Logger.getLogger(SignManager.class.getName()).log(Level.SEVERE, "find class error", e);
        }
        return null;
    }

    private static String md5(String str) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(str.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            Logger.getLogger(SignManager.class.getName()).log(Level.SEVERE, "find md5mtd error", e);
            return "";
        }
    }

    private static String toUpperCase(String str) {
        return str.toUpperCase();
    }

    public static void main(String[] args) {
        String account = "testAccount";
        String token = "testToken";
        String timestamp = "123456789";
        String sign = getSign(account, token, timestamp);
        System.out.println("Generated Sign: " + sign);

        SimpleService simpleService = new SimpleServiceImpl();

        // 获取代理实例
        SimpleService proxyInstance = SimpleServiceInvocationHandler.getProxyInstance(simpleService);

        // 调用代理实例的方法
        proxyInstance.doSomething();
    }

    String token = "{\n" +
            "    \"sourceChannel\": \"Organic\",\n" +
            "    \"packageName\": \"com.tcssj.mbjmb\",\n" +
            "    \"adid\": \"\",\n" +
            "    \"version\": \"12.0.0\",\n" +
            "    \"uuId\": \"\",\n" +
            "    \"userId\": \"\"\n" +
            "}";
}
