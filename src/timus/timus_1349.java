package timus;

import java.util.Scanner;

public class timus_1349 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double n = in.nextDouble();
        double a = 1;
        double b = 1;
        double c = 1;

        while (a <= 100){
            double aa = Math.pow(a, n);
            b = 1;
            while (b <= 100){
                if (b == a) {
                    b++;
                }
                double bb = Math.pow(b, n);
                c = 1;
                while (c <= 100){
                    if (c == b || c == a){
                        c++;
                        if (c == b || c == a){
                            c++;
                            }
                    }
                    double cc = Math.pow(c, n);
                    if ((aa + bb) == cc){
                        System.out.println( (int) a + " " + (int) b + " " + (int) c);
                        return;
                    }
                    c++;
                }
                b++;
            }
            a++;
        }
        System.out.println(-1);
        in.close();
    }
}
