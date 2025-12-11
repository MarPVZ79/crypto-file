package com.javarush.crypto.service;

import com.javarush.crypto.exception.CryptoException;

import java.nio.file.Files;
import java.nio.file.Path;

public class ValidationService {

    public void isValidKey(int key, int alphabetCount) throws CryptoException {
        // ключ от 0 и до (размер алфавита - 1
        if ((key <= 0)  || (key > alphabetCount - 1)) {
            throw new CryptoException("Ключ не прошел проверку");
        }
    }

    public void ValidationTextForEncoding(String text) throws CryptoException {
       //проверка на пусто
        if (text == null || text.trim().isEmpty()){
           throw new CryptoException("Текст для обработки пустой");
       }
    }

    public void ValidateAlphabet(int alphabetCount) throws CryptoException {
        //проверка заполнен ли алфавит
        if (alphabetCount == 0)  {
            throw new CryptoException("Не заполнен основной алфавит");
        }
    }
    // валидация  входящего файла
    public void ValidateInFile(Path filePath) throws CryptoException {
        if (!Files.exists(filePath)){
            throw new CryptoException("Файл не существует " + filePath);
        }
        if (!Files.isReadable(filePath)){
            throw new CryptoException("Нет прав на чтение файла " + filePath);
        }
        if (!isFileExtension(filePath.getFileName().toString(), "txt")){
            throw new CryptoException("Файл имеет отличное расширение от *.txt " + filePath.getFileName().toString());
        }
    }
     //валидация расширения файла
     public boolean isFileExtension(String fileName, String exc) {
        return ((fileName.toLowerCase()).endsWith("." + exc.toLowerCase()));
     }
}
