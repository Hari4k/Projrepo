package ifexample;

import java.util.Scanner;

public class Elseifsample {

	public static void main(String[] args) {
		
		System.out.println("Enter a number");
		Scanner s= new Scanner(System.in);
		int n=s.nextInt();
		if (n>0) {
			System.out.println(n+" is +ve");
		}
		else if(n==0){
			System.out.println("The number entered is Zero");
		}
		else {
			System.out.println(n+" is -ve");
		}

	}
}