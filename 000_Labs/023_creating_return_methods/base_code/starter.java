/*
 *  Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
    public static double pow(int a, int b) {
        double res = 1;
        boolean negEx = false;
        if (b < 0) {
            negEx = true;
            b = -b;
        }
        for (int i = 0; i < b; i++) {
            res *= a;
        }
        if (negEx) return 1.0 / res;
        return res;
    }

    public static void main(String args[]) {
        System.out.println(pow(5, -3));
        System.out.println(pow(50, 0));
        System.out.println(pow(2, 5));
    }
}
