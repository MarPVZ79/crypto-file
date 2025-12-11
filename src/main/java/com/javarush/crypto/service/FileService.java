package com.javarush.crypto.service;

import com.javarush.crypto.exception.CryptoException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileService {
    //готовим место для нового файла
    public Path createDir(String pathFile) throws CryptoException{
       try {
           Path path = Path.of(pathFile);
           //если файл уже существует, удаляем
           if (Files.exists(path)) {
               Files.delete(path);
           } else {
               Path parentDir = path.getParent();
               // если нет директории, создаем
               if (parentDir != null && !Files.exists(parentDir)) {
                   Files.createDirectories(parentDir);
               }
           }
           return path;
       } catch (IOException e) {
           throw new CryptoException("Ошибка подготовки выходного файла: " + e.getMessage(), e);
       }
    }
    //запись в файл
    public void writeFileLine(Path path, String content) throws CryptoException{
        try {
            Files.writeString(path, content, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new CryptoException("Ошибка записи в файл: " + e.getMessage(), e);
        }
    }
}
