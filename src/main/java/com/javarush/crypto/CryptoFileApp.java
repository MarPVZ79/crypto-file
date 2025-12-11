package com.javarush.crypto;

import com.javarush.crypto.core.CryptoProperties;
import com.javarush.crypto.exception.CryptoException;
import com.javarush.crypto.model.ProcessingResult;
import com.javarush.crypto.service.CryptoService;
import java.util.Scanner;

public class CryptoFileApp {

    private final Scanner scanner;
    private final CryptoService cryptoService;

    public CryptoFileApp(){
        this.scanner = new Scanner(System.in);
        this.cryptoService = new CryptoService();
    }

    public static void main(String[] args){
        CryptoFileApp app = new CryptoFileApp();
        CryptoProperties.Property();
        app.run();
    }

    public void run(){
        boolean isChoiceMenu = true;
        printWelcomeMessage();
        while (isChoiceMenu){
            showMainMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    processApp("\nКодирование файла:", 1);
                    break;
                case "2":
                    processApp("\nДекодирование файла:", 2);
                    break;
                case "0":
                    System.out.println("\nДо свидания!");
                    isChoiceMenu = false;
                    break;
                default:
                    System.out.println("\nНеверный выбор! Попробуйте снова.\n");
            }
        }
    }
    private void printWelcomeMessage(){
        String Welcome_Info= "Шифр Цезаря для обработки файла "+ CryptoProperties.version;
        System.out.println("-".repeat(Welcome_Info.length()+6));
        System.out.println("---"+Welcome_Info+"---");
        System.out.println("-".repeat(Welcome_Info.length()+6));
    }

    private void showMainMenu(){
        System.out.println("ГЛАВНОЕ МЕНЮ: ");
        System.out.println("1. Закодировать файл");
        System.out.println("2. Декодировать файл с использованием ключа");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    private void processApp(String intormation, int type){
        System.out.println(intormation);
        try {
            String inputFile  = getInputFilePath();
            String outputFile = getOutputFilePath();
            int    cryptoKey  = getCryptoKey();

            ProcessingResult result = cryptoService.CryptoExecute(type, inputFile, outputFile, cryptoKey);
            displaySuccessResult(result, inputFile, outputFile);

        } catch (CryptoException e) {
            displayError(e.getMessage());
        }
    }

    private String getInputFilePath(){
        System.out.print("\nВведите путь к исходному файлу и его имя: ");
        return scanner.nextLine().trim();
    }

    private String getOutputFilePath(){
        System.out.print("\nВведите путь для результата и имя файла в который запишем результат: ");
        return scanner.nextLine().trim();
    }

    private int getCryptoKey(){
        System.out.print("\nВведите ключ Цезаря: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private void displaySuccessResult(ProcessingResult result, String inputFile, String outputFile){
        System.out.println("\n " + result.getMessage());
        System.out.println("Исходный файл: " + inputFile);
        System.out.println("Результат: " + outputFile);
        System.out.println("");
    }

    private void displayError(String message){
        System.out.println("\n Ошибка: " + message + "\n");
    }

}
