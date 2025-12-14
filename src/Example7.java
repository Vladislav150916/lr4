
public class Example7 {
    public static void main(String[] args) {
        int x = 9;
        int y = 9;
        int number = 10;

        int [][] array = new int[x][y];

        for (int i = 0; i < x; i++){
            if (i % 2 == 0){
                for (int j = 0; j < y; j++){
                    array[i][j] = number++;
                }
            } else {
                for (int j = (y - 1); j >= 0; j--){
                    array[i][j] = number++;
                }
            }
        }

        for (int i = 0; i < x; i++){
            for (int j = 0; j < y; j++){
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
