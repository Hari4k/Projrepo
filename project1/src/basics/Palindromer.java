package basics;

import java.util.Scanner;

public class Palindromer {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.print("Enter the number:");
		int num=s.nextInt();
		int rem=0;
		int rev=0;
		int temp=num;
		while(num!=0) {
			rem=num%10;
			rev=rev*10+rem;
			num=num/10;
		}
		if(temp==rev) {
			System.out.println(temp+" IS PALINDROME");
		}
		else {
			System.out.println(temp+" IS NOT PALINDROME");
		}
		

	}

}
