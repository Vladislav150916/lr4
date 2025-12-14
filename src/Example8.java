
import java.util.Scanner;

public class Example8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите текст для шифрования: ");
        String text = in.nextLine();
        System.out.println("Введите ключ: ");
        int key = in.nextInt();

        System.out.println("Текст после преобразования: ");
        char[] arrayChar = text.toCharArray();
        for (int i =0; i < arrayChar.length; i++) {
            if (arrayChar[i] != ' ') {
                arrayChar[i] += key;
            }
            System.out.print(arrayChar[i]);
        }
        System.out.println("\nВыполнить обратное преобразование? (y/n)");
        in.nextLine(); //поглощает перевод каретки, чтобы не записался в следующую строку
        String answer = in.nextLine();
        boolean isEnd = false;
        while (!isEnd) {
            switch (answer) {
                case "y":
                    System.out.println("Текст после обратного преобразования: ");
                    for (int i = 0; i < arrayChar.length; i++) {
                        if (arrayChar[i] != ' ') {
                            arrayChar[i] -= key;
                        }
                        System.out.print(arrayChar[i]);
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
