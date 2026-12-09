package ifexample;

import java.util.Scanner;

public class Lincense {

	public static void main(String[] args) {
		System.out.print("Enter Age:");
		Scanner s= new Scanner(System.in);
		int num=s.nextInt();
		if (num<18) {
			System.out.println("Ineligible");
		}
		else {
			System.out.println("Eligible");
		}
	}
}
