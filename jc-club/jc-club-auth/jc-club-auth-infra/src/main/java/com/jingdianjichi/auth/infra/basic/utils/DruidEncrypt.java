package com.jingdianjichi.auth.infra.basic.utils;

import com.alibaba.druid.filter.config.ConfigTools;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

public class DruidEncrypt {

    private static String publicKey;
    private static String privateKey;

    static {
        try {
            String[] genKeyPair = ConfigTools.genKeyPair(512);
            privateKey = genKeyPair[0];
            publicKey = genKeyPair[1];
            System.out.println("publicKey = " + publicKey);
            System.out.println("privateKey = " + privateKey);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (NoSuchProviderException e) {
            e.printStackTrace();
        }
    }

    public static String encrypt(String plainText){
        try {
            String encrypt = ConfigTools.encrypt(privateKey, plainText);
            return encrypt;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String decrypt(String encryptText){
        try {
            String decrypt = ConfigTools.decrypt(publicKey, encryptText);
            return decrypt;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static void main(String[] args) {

        String password = "root654321";
        String encryptedPassword = encrypt(password);

        if (encryptedPassword != null) {
            System.out.println("Encrypted: " + encryptedPassword);
            String decryptedPassword = decrypt(encryptedPassword);
            System.out.println("Decrypted: " + decryptedPassword);
        } else {
            System.out.println("Encryption failed.");
        }
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        String name = "admin";
        String encrypt = encrypt(name);
        if (encrypt != null) {
            System.out.println("Encrypted: " + encrypt);
            String decryptedPassword = decrypt(encrypt);
            System.out.println("Decrypted: " + decryptedPassword);
        } else {
            System.out.println("Encryption failed.");
        }

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        String ip = "192.168.222.130";
        String encrypt1 = encrypt(ip);
        if (encrypt1 != null) {
            System.out.println("Encrypted: " + encrypt1);
            String decryptedPassword = decrypt(encrypt1);
            System.out.println("Decrypted: " + decryptedPassword);
        } else {
            System.out.println("Encryption failed.");
        }



    }

}
