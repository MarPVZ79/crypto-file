package com.javarush.crypto.exception;

//непроверяемые
public class CryptoRuntimeException  extends RuntimeException{

    public CryptoRuntimeException(String message){
        super(message);
    }
}
