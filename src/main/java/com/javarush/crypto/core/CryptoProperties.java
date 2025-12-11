package com.javarush.crypto.core;

import com.javarush.crypto.exception.CryptoRuntimeException;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class CryptoProperties {
    public static String version;

    CryptoProperties(){
        Property();
    }

    public static void Property() throws CryptoRuntimeException {
        Properties properties = new Properties();
        FileInputStream fileInputStream = null;
        try{
            fileInputStream = new FileInputStream("src/main/resources/config.properties");
            properties.load(fileInputStream);
            version = properties.getProperty("version");
        } catch (IOException e) {
            throw new CryptoRuntimeException(e.getMessage());
        } finally {
            if (fileInputStream != null) {
                try{
                    fileInputStream.close();
                } catch (IOException e) {
                    throw new CryptoRuntimeException(e.getMessage());
                }
            }
        }
    }
}
