package com.javarush.crypto.exception;

//проверяемые

public class CryptoException extends Exception{

    public CryptoException(String message){
        super(message);
    }
    //непроверяемые
    public CryptoException(String message, Throwable cause){
        super(message, cause);
    }
}
