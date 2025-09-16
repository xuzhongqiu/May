package com.nash.may;

//import android.util.Base64;
import android.os.Build;

import androidx.annotation.RequiresApi;

import java.io.UnsupportedEncodingException;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.spec.AlgorithmParameterSpec;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class AESUtil2 {
    private static final String KEYSTORE_PROVIDER = "AndroidKeyStore";
    private static final String PBE_KEYSTORE_KEY = "PBE_KEYSTORE_KEY";
    private static final String KEY_ALIAS = "AES_KEYSTORE_KEY";
    private static final String PBE_CIPHER_ALGORITHM = "PBEWithSHA256And256BitAES-CBC-BC";
    private static final String AES_CIPHER_ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final String PBKDF2_ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int KEY_LENGTH = 256;
    private static final int ITERATION_COUNT = 10000;
/*
    public static byte[] base64ToDecode(String str) {
        byte[] byteStr = Base64.decode(str, Base64.DEFAULT);
        return byteStr;
    }

    public static String encode(byte[] key) {
        return Base64.encodeToString(key, Base64.DEFAULT);
    }*/

    public static String encrypt(String content, String key) {
        return encrypt(content,  key.getBytes());
    }

    public static String encrypt(String content, byte[] key) {
        try {
            SecretKeySpec skey = new SecretKeySpec(key, "AES");
            IvParameterSpec iv = new IvParameterSpec(key, 0, 16);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] byteContent = content.getBytes(StandardCharsets.UTF_8);
            cipher.init(Cipher.ENCRYPT_MODE, skey, iv);
            byte[] result = cipher.doFinal(byteContent);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                return result != null ? Base64.getEncoder().encodeToString(result).replaceAll("\\s", "") : "";
            }
            return "";
            //return encode(result);
        } catch (Exception e) {
            e.printStackTrace();
            return content;
        }
    }

    public static String decrypt(String content, String key) {
        return decrypt(content, key.getBytes());
    }

    public static String decrypt(String content, byte[] key) {
        try {
            SecretKeySpec skey = new SecretKeySpec(key, "AES");
            IvParameterSpec iv = new IvParameterSpec(key, 0, 16);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, skey, iv);
            //Base64.getDecoder().decode(content)
            byte[] result = cipher.doFinal(Base64.getDecoder().decode(content));

            return result != null ? new String(result) : "";
            //return new String(result);
        } catch (Exception e) {
            return content;
        }
    }
}
