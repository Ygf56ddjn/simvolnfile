import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {

            String content = new String(Files.readAllBytes(Paths.get("file.txt")));


            content = content.replaceAll("[^A-Z]", "");


            Map<Character, Integer> charCount = new HashMap<>();


            for (int i = 1; i < content.length() - 1; i++) {
                char prev = content.charAt(i - 1);
                char current = content.charAt(i);
                char next = content.charAt(i + 1);


                if (prev == next) {

                    charCount.put(current, charCount.getOrDefault(current, 0) + 1);
                }
            }


            char mostFrequent = ' ';
            int maxCount = 0;

            for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
                if (entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    mostFrequent = entry.getKey();
                } else if (entry.getValue() == maxCount && entry.getKey() < mostFrequent) {

                    mostFrequent = entry.getKey();
                }
            }

            
            if (mostFrequent != ' ') {
                System.out.println("Самый частый символ между одинаковыми: " + mostFrequent);
                System.out.println("Встречается " + maxCount + " раз(а)");
            } else {
                System.out.println("Нет подходящих комбинаций");
            }

        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }
}