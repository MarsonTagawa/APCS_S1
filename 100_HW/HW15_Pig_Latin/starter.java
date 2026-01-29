/*
   * Author:
   * Date:
   * Collaborator(s):
*/

class starter {
    public static void main(String args[]) {
        String sentence="abacus is an mathematical instrument";
        String[] vowels={"a","e","i","o","u"};
        String result = "";

        int start = 0;

        for (int i = 0; i <= sentence.length(); i++) {
            if (i == sentence.length() || sentence.charAt(i) == ' ') {
                String word = sentence.substring(start, i);
                String pig = "";

                boolean firstIsVowel = false;
                for (int v = 0; v < vowels.length; v++) {
                    if (word.substring(0,1).equals(vowels[v])) {
                        firstIsVowel = true;
                        break;
                    }
                }

                if (firstIsVowel) {
                    pig = word + "way";
                } else {
                    boolean secondIsVowel = false;
                    if (word.length() > 1) {
                        for (int v = 0; v < vowels.length; v++) {
                            if (word.substring(1,2).equals(vowels[v])) {
                                secondIsVowel = true;
                                break;
                            }
                        }
                    }

                    if (secondIsVowel) {
                        pig = word.substring(1) + word.substring(0,1) + "ay";
                    } else if (word.length() > 2) {
                        pig = word.substring(2) + word.substring(0,2) + "ay";
                    } else {
                        pig = word.substring(1) + word.substring(0,1) +
