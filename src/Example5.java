import java.util.Random;

public class Example5 {
    public static void main(String[] args) {
        Random random = new Random();
        int x = 3;
        int y = 5;

        int [][] array = new int[x][y];
        System.out.println("array before sort: ");
        for (int i = 0; i < x; i++){
            for (int j = 0; j < y; j++){
                array[i][j] = random.nextInt(10);
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        int[][] finalArray = new int[y][x];
        System.out.println("array after sort: ");
        for (int j = 0; j <y; j++){
            for (int i = 0; i < x; i++){
                finalArray[j][i] = array[i][j];
                System.out.print(finalArray[j][i] + " ");
            }
            System.out.println();
        }

    }
}
