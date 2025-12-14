
import java.util.Scanner;

public class Example10 {
    public static void main(String[] args) {
            Scanner in = new Scanner(System.in);

            System.out.println("Введите буквы своего алфавита подряд без пробелов:");
            String alf = in.nextLine();
            System.out.println("Ваш алфавит: " + alf + "\nКоличество символов в алфавите: " + alf.length());
            char[] alfChar = alf.toCharArray();

            System.out.println("Введите текст для шифрования: ");
            String text = in.nextLine();
            char[] textChar = text.toCharArray();

            //Проверка на что, что текст состоит только из букв созданного алфавита
            for (int i = 0; i < textChar.length; i++) {
                boolean isCharCorrect = false;
                for (int j = 0; j < alfChar.length; j++) {
                    if (textChar[i] == alfChar[j]){
                        isCharCorrect = true;
                        break;
                    }
                }
                if (!isCharCorrect){
                    System.out.println("Вы ввели текст, который содержит символы, не входящие в алфавит. Введите корректный текст:");
                    text = in.nextLine();
                    textChar = text.toCharArray();
                    i = -1; //начать цикл сначала
                }
            }




            System.out.println("Введите ключ от 1 до " + (alf.length() - 1));
            int key = in.nextInt();
            //Проверка на корректность введенного ключа
            boolean isKeyCorrect = false;
            while (!isKeyCorrect) {
                if (key < 1 || key > (alf.length() - 1)) {
                    System.out.println("Введен некорректный ключ. Введите ключ от 1 до " + (alf.length() - 1));
                    key = in.nextInt();
                } else {
                    isKeyCorrect = true;
                }
            }

            System.out.println("Текст после преобразования: ");
            for (int i = 0; i < textChar.length; i++) {
                if (textChar[i] != ' ') {
                    for (int j = 0; j < alfChar.length; j++){
                        if (textChar[i] == alfChar[j]){
                            if ((j + key) > (alfChar.length - 1)){
                                textChar[i] = alfChar[j + key - alfChar.length];
                            } else {
                                textChar[i] = alfChar[j + key];
                            }
                            break;
                        }
                    }
                }
                System.out.print(textChar[i]);
            }
            System.out.println("\nВыполнить обратное преобразование? (y/n)");
            in.nextLine(); //поглощает перевод каретки, чтобы не записался в следующую строку
            String answer = in.nextLine();
            boolean isEnd = false;
            while (!isEnd) {
                switch (answer) {
                    case "y":
                        System.out.println("Текст после обратного преобразования: ");
                        for (int i = 0; i < textChar.length; i++) {
                            if (textChar[i] != ' ') {
                                for (int j = 0; j < alfChar.length; j++){
                                    if (textChar[i] == alfChar[j]){
                                        if ((j - key) < 0){
                                            textChar[i] = alfChar[j - key + alfChar.length];
                                        } else {
                                            textChar[i] = alfChar[j - key];
                                        }
                                        break;
                                    }
                                }
                            }
                            System.out.print(textChar[i]);
                        }
                        isEnd = true;
                        break;
                    case "n":
                        System.out.println("До свидания!");
                        isEnd = true;
                        break;
                    default:
                        System.out.println("Введите корректный ответ: ");
                        answer = in.nextLine();
                }
            }
            in.close();
        }
}

