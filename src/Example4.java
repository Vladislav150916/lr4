
public class Example4 {
    public static void main(String[] args) {
        int x = 8;

        String [][] figure = new String[x][x];

        for (int i = 0; i < x; i++){
            for (int j = 0; j < x; j++){
                if (j > i){
                    figure[i][j] = "";
                } else {
                    figure[i][j] = "x";
                }
            }
        }

        for (int i = 0; i < x; i++){
            for (int j = 0; j < x; j++){
                System.out.print(figure[i][j]);
            }
            System.out.println("");
        }
    }
}
