/*
 * Author:
 * Date:
 */

import java.util.*;

class starter {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] words=new String[10];
        int wordCount=0;
        
        int start=0;
        for (int i=0;i<str.length();i++) {
            if (str.charAt(i)==' ') {
                words[wordCount]=str.substring(start, i);
                wordCount++;
                start = i+1;
            }
        }
        words[wordCount] = str.substring(start);
        wordCount++;

        for (int i=wordCount-1;i>-1;i--) {
            System.out.print(words[i] + " ");
        }
    }
}