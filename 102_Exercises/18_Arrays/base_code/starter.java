/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		int num=0;
		 int[] arr=new int[1001];
		 int[] arr2=new int[1001];
		 for(int i=0;i<arr.length;i++) {
		 	num+=3;
		 	arr[i] = num;
		 }
		 num=1000;
		 for(int i=0;i<arr2.length;i++) {
		 	arr2[i] = num;
		 	num--;
		 }
		 for(int i=0;i<arr.length;i++) {
		 	System.out.println(arr[i] + "       " + arr2[i]);
		 }
	}
}
