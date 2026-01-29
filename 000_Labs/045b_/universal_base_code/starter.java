/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/

		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();

        
        for(int i=0;i<word.length();i++){
	        int index=word.indexOf(" ");
	        while(index!=-1){
	            word=word.substring(0,index) + word.substring(index+1);
	            index=word.indexOf(" ");
	        }
        }
        word=word.toUpperCase();

		if(Math.random()>0.5){
			int len=word.length();
			for(int i=len-1;i>=0;i--){
				word+=word.substring(i,i+1);
			}
			word=word.substring(len);
		}
		
		
		int dir=(int)(Math.random()*3+1),
		
			size=word.length()+5,
		
			rand=(int)(Math.random()*(size-word.length())),
			randSize=(int)(Math.random()*size);
			
        String[][] arr=new String[size][size];
        for(int i=0;i<arr.length;i++){
        	for(int j=0;j<arr[0].length;j++){
        		arr[i][j]=letters[(int)(Math.random()*letters.length)];
        	}
        }
        
        dir=2;
		if(dir==1){
			for(int i=0;i<word.length();i++){
				arr[randSize][i+rand]=word.substring(i,i+1);
			}
		}
		
		if(dir==2){
			for(int i=0;i<word.length();i++){
				arr[i+rand][randSize]=word.substring(i,i+1);
			}
		}
		
		if(dir==3){
			int rand2=(int)(Math.random()*(size-word.length()));
			
			if(Math.random()<0.5){
				for(int i=0;i<word.length();i++){
					arr[i+rand][i+rand2]=word.substring(i,i+1);
				}
			} else {
			    for(int i=0;i<word.length();i++){
					arr[i+rand][Math.abs(i-size)-rand2]=word.substring(i,i+1);
				}
			}
		}
		
		
        for(int i=0;i<arr.length;i++){
        	for(int j=0;j<arr[0].length;j++){
        		System.out.print(arr[i][j] + " ");
        	}
        	System.out.println();
        }

		
		
	}
}
