import java.util.Random;

public class Example6 {
    public static void main(String[] args) {
        Random random = new Random();
        int x = 5;
        int y = 8;
        int bound = 10; //ограничение диапазона рандомных чисел
        int deleteStr = random.nextInt(x); // выбор случайных строки и столбца для удаления
        int deleteStolb = random.nextInt(y);

        int [][] array = new int[x][y];
        System.out.println("array before sort: ");
        for (int i = 0; i < x; i++){
            for (int j = 0; j < y; j++){
                array[i][j] = random.nextInt(bound);
                System.out.print(array[i][j] + " ");
                if (i == deleteStr || j == deleteStolb){
                    array[i][j] = bound; //присвоение числу маркера для удаления
                }
            }
            System.out.println();
        }
        int[][] finalArray = new int[x - 1][y - 1];

        System.out.println("deleted stroka " + (deleteStr + 1) + ", deleted stolb " + (deleteStolb + 1));
        System.out.println("array after sort: ");

        boolean strDel = false;
        boolean stolbDel = false;
        for (int i = 0; i < (x - 1); i++){
            stolbDel = false;
            for (int j = 0; j < (y - 1); j++){
                if (stolbDel & !strDel){
                    finalArray[i][j] = array[i][j + 1];
                    System.out.print(finalArray[i][j] + " ");
                    continue;
                }
                if (stolbDel & strDel){
                    finalArray[i][j] = array[i + 1][j + 1];
                    System.out.print(finalArray[i][j] + " ");
                    continue;
                }
                if (array[i][j] == bound){ //Удаленное значение. Строка или столбец?
                    if (array[i][j + 1] == bound){ //строка удалена
                        strDel = true;
                        if (array[i + 1][j] != bound) { //убеждаемся не удален ли столбец
                            finalArray[i][j] = array[i + 1][j];
                        } else { //выясняем что удалены и строка и столбец
                            finalArray[i][j] = array[i + 1][j + 1];
                            stolbDel = true;
                        }
                        System.out.print(finalArray[i][j] + " ");
                        continue;
                    } else { //столбец удален
                        if (strDel) { //была ли ранее удалена строка
                            finalArray[i][j] = array[i + 1][j + 1];
                        } else {
                            finalArray[i][j] = array[i][j + 1];
                        }
                        stolbDel = true;
                        System.out.print(finalArray[i][j] + " ");
                        continue;
                    }
                }
                if (strDel) { //была ли ранее удалена строка
                    finalArray[i][j] = array[i + 1][j];
                } else {
                    finalArray[i][j] = array[i][j];
                }
                System.out.print(finalArray[i][j] + " ");
            }
            System.out.println();
        }
    }
}
