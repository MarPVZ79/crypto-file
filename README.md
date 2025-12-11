Шифр Цезаря

// USE Case 1: Кодирование файла

// USE Case 2: Декодирование файла

Core - бизнес логика, константы [Alphabet.java](src/main/java/com/javarush/crypto/core/Alphabet.java)
[CryptoCode.java](src/main/java/com/javarush/crypto/core/CryptoCode.java)

Model (Domain) - модель данных [ProcessingResult.java](src/main/java/com/javarush/crypto/model/ProcessingResult.java)

Service - работа с файлами, валидация [CryptoService.java](src/main/java/com/javarush/crypto/service/CryptoService.java),
[FileService.java](src/main/java/com/javarush/crypto/service/FileService.java),
[ValidationService.java](src/main/java/com/javarush/crypto/service/ValidationService.java)

Exception - кастомные исключения для нашей логики [CryptoException.java](src/main/java/com/javarush/crypto/exception/CryptoException.java)

Ресурсы - настройки 
[config.properties](src/main/resources/config.properties)

// Тесты - для покрытия логики