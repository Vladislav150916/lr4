
public class Example3 {
    public static void main(String[] args) {
        int x = 5;
        int y = 20;

        int [][] figure = new int[x][y];

        for (int i = 0; i < x; i++){
            for (int j = 0; j < y; j++){
                figure[i][j] = 2;
            }
        }

        for (int i = 0; i < x; i++){
            for (int j = 0; j < y; j++){
                System.out.print(figure[i][j]);
            }
            System.out.println("");
        }
    }
}
