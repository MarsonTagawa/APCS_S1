/*
 *  Author:  
 *  Date: 
 */

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		int[] arr = new int[(int)(Math.random() * (200 - 50) + 51)];
		int min = 10000, max = 0, sum = 0;

		for (int i = 0; i < arr.length; i++) {
			int rand = (int)(Math.random() * 100);
			arr[i] = rand;
			sum += rand;
			max = Math.max(max, rand);
			min = Math.min(min, rand);
		}

		double average = (double)sum / arr.length;
		System.out.println("min: " + min);
		System.out.println("max: " + max);
		System.out.println("average: " + average);
	}
}
