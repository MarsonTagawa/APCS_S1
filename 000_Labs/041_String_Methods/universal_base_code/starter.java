import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
public static void main(String args[]) {
// Your code goes below here
BaseClass test = new BaseClass();
 String full = "Arnold Swagsaklsdfjslakfiurpqr";
        int man = full.indexOf(" ");
        String lastName = full.substring(man + 1);
        System.out.print("Last name: " + lastName);
    }
}
