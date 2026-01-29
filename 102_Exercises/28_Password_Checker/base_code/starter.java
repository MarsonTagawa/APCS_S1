import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
		int s1count=0,s2count=0,both=0;
		boolean s1,s2;
		String[] special={"!","@","#","$","%","^","&","*"};
		
        for(int k=0;k<passwords.length;k++){
            s1=false;
            s2=false;
            
            if(passwords[k].length()>=8){
                s1count++;
                s1=true;
            }
            for(int j=0;j<special.length;j++){
                if(passwords[k].contains(special[j])){
                    s2count++;
                    s2=true;
                    break;
                }
            }
            if(s1 && s2){
                s1count--;
                s2count--;
                both++;
            }
        }
        
		System.out.println("s1:" + s1count);
        System.out.println("s2:" + s2count);
        System.out.println("both:" + both);
        System.out.println("other:" + (passwords.length-(s1count+s2count+both)));
	}
}
