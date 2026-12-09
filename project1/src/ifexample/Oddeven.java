package ifexample;
import java.util.Scanner;
public class Oddeven {

	public static void main(String[] args) {
		System.out.print("Enter a number:");
		Scanner s= new Scanner(System.in);
		int num=s.nextInt();
		if (num%2==0) {
			System.out.println(num+" Is even");
		}
		else {
			System.out.println(num+" Is odd");
		}
	}
}
