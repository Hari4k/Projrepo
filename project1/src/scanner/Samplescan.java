package scanner;
import java.util.*;
public class Samplescan {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Base:");
		int b=sc.nextInt();
		System.out.println("Enter Height:");
		int h=sc.nextInt();
		int area=(b*h)/2;
		System.out.println("Area:"+area);

	}

}
