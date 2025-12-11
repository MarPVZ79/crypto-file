package com.javarush.crypto.core;

import com.javarush.crypto.exception.CryptoException;
import com.javarush.crypto.service.ValidationService;

public class CryptoCode {
    private final ValidationService validationService;

    public CryptoCode() {
        this.validationService = new ValidationService();
    }

    public String encodeText(String text, int key) throws CryptoException{
        validationService.ValidationTextForEncoding(text);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++){
                 Integer idx = Alphabet.ALPHABET_MAP.get(text.charAt(i));
                 //проверить что он есть в вашем алфавите. Если его нет, пропускаем этот символ. ??
                 if (idx != null) {
                   idx = idx + key;
                    if (idx >= Alphabet.ALPHABETCOUNT - 1) {
                     idx = idx - Alphabet.ALPHABETCOUNT;
                  }
                    result.append(Alphabet.ALPHABET_IDX_MAP.get(idx));
                }
        }
        return result.toString();
    }

    public String decodeText(String text, int key) throws CryptoException{
        validationService.ValidationTextForEncoding(text);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++){
                 Integer idx = Alphabet.ALPHABET_MAP.get(text.charAt(i));
                 if (idx == null) {
                //Если нет — тебя ломают хакеры. Паникуй (ну, или верни ошибку).
                   throw new CryptoException("Попытка взлома, в декодоре нет символа <" + text.charAt(i) + ">");
                 } else {
                     idx = idx - key;
                     if (idx < 0) {
                         idx = idx + Alphabet.ALPHABETCOUNT;
                     }
                     result.append(Alphabet.ALPHABET_IDX_MAP.get(idx));
                 }
        }
        return result.toString();
    }
}
