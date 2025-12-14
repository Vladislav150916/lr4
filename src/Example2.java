
public class Example2 {
    public static void main(String[] args) {
        int figure = 8;
        int y;
        int x;

        for (y = 1; y <= figure; y++){
            x = 0;
            do {
               System.out.print("x");
               x++;
           }
           while (x < y);

           System.out.println("");
        }
    }
}
