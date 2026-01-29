/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("width:");
		int x=sc.nextInt();
		System.out.println("height:");
		int y=sc.nextInt();
		for(int i=0;i<x;i++){
			for(int j=0;j<y;j++){
				System.out.print("& ");
			}
			System.out.println();
		}
	}
}
