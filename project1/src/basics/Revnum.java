package basics;
import java.util.*;
public class Revnum {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.print("Enter the number:");
		int num=s.nextInt();
		int rem=0;
		int rev=0;
		while(num!=0) {
			rem=num%10;
			rev=rev*10+rem;
			num=num/10;
		}
		System.out.println("Reversed number is :"+rev);
	}
}
