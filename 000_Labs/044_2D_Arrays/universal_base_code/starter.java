/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		int[][] arr=new int[4][3];
		int count=0;
		
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[0].length;j++){
				arr[i][j]=(int)(Math.random()*100);
				count+=arr[i][j];
			}
		}
		
		System.out.println(count/(arr[0].length*arr.length));
	}
}
