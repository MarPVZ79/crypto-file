package com.javarush.crypto.service;

import com.javarush.crypto.core.Alphabet;
import com.javarush.crypto.core.CryptoCode;
import com.javarush.crypto.exception.CryptoException;
import com.javarush.crypto.model.ProcessingResult;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CryptoService {
    private final FileService fileService;
    private final CryptoCode cryptoCode;
    private final ValidationService validationService;

    public CryptoService() {
        this.fileService = new FileService();
        this.cryptoCode = new CryptoCode();
        this.validationService = new ValidationService();
    }

    public ProcessingResult CryptoExecute(int action, String inputFile, String outputFile, int cryptoKey) throws CryptoException {
        //проверка заполнения алфавита
        validationService.ValidateAlphabet(Alphabet.ALPHABETCOUNT);
        //проверка входяшего ключа
        validationService.isValidKey(cryptoKey, Alphabet.ALPHABETCOUNT);
        Path path = Path.of(inputFile);
        //проверка входящего файла (сушествует, расширение, права)
        validationService.ValidateInFile(path);
        //проверка исходящего файла/  если существует нужно будет перезаписать
        if (!validationService.isFileExtension(outputFile, "txt")) {
            throw new CryptoException("Ошибка формата исходящего файла");
        }
        //исходящий файл, создаем директорию, если требуется/ удалляем файл, если уже существует
        Path pathOut = fileService.createDir(outputFile);
        //обработка кусками с сохранением
        try (BufferedReader reader = Files.newBufferedReader(path)){
            String context;
            String text;
            while((context = reader.readLine()) != null){
              if (action == 1) {
                  text = cryptoCode.encodeText(context, cryptoKey);
              } else {
                  text = cryptoCode.decodeText(context, cryptoKey);
              }
              //перезаписываем файл
              fileService.writeFileLine(pathOut, text + "\n");
            }
        } catch (IOException e) {
            throw new CryptoException("Ошибка обработки файла: "+ e.getMessage());
        }
        return new ProcessingResult(true, "Текст успешно обработан");
    }
}
