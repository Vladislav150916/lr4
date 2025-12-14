package timus;

import java.util.Arrays;
import java.util.Scanner;

public class timus_1025 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int K = in.nextInt();
        int[] array = new int[K];

        for (int i = 0; i < array.length; i++){
            array[i] = in.nextInt();
        }

        int result = 0;
        int groupsToWin = (K / 2 + 1);
        Arrays.sort(array);
        for (int i = 0; i < groupsToWin; i++){
            result += (array[i] / 2 + 1);
        }
        System.out.println(result);
        in.close();
    }
}
