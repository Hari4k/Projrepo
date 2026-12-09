package Array;

import java.util.Scanner;

public class Sumofarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
		int s=sc.nextInt();
		int ar1[]=new int [s];
		int ar2[]=new int [s];
		int ar3[]=new int [s];
		System.out.println("First array");
		for (int i=0;i<s;i++) {
			System.out.print("Enter element "+(i+1)+":");
			int num=sc.nextInt();
			ar1[i]=num;
		}
		System.out.println("Second array");
		for (int i=0;i<s;i++) {
			System.out.print("Enter element "+(i+1)+":");
			int num=sc.nextInt();
			ar2[i]=num;
		}
		System.out.println("Sum of array:");
		for (int i=0;i<s;i++) {
			 ar3[i]=ar2[i]+ar1[i];
			 System.out.print(ar3[i]+"\t");
		}
	}
}
