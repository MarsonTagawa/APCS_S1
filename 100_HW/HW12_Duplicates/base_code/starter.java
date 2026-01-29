/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		int[] arr=new int[20];
		
		
		for(int i=0;i<arr.length;i++){
			arr[i]=(int)(Math.random()*(10)+1);
		}
		System.out.println("Array: " + Arrays.toString(arr));
		
		
		int target=(int)(Math.random()*(10)+1);
		int duplicates=0;
		boolean duplicatesFound=false;
		System.out.println("target: " + target);
		System.out.print("indexes: ");
		boolean first=true;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target){
				if(!first) System.out.print(", ");
				System.out.print(i);
				first=false;
				duplicatesFound=true;
				duplicates++;
			}
		}
		if (!duplicatesFound) System.out.print("No " + target + "s found");
		System.out.println();
		if(!duplicatesFound) System.out.println("No " + target + "s found");
		System.out.println();
		
		
		duplicatesFound=false;
		for(int i=0;i<arr.length-1;i++){
			if(arr[i]==arr[i+1]) {
				System.out.println("Two in a Row found of " + arr[i] + " at indexes: " + i + " and " + (i+1));
				duplicatesFound=true;
			}
		}
		if(!duplicatesFound) System.out.println("No Two in a Row found");
	}
}
