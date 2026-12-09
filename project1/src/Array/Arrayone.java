package Array;
import java.util.*;
public class Arrayone {

	public static void main(String[] args) {
		int arrsam[]=new int [5];
		Scanner s=new Scanner(System.in);
		for (int i=0;i<=4;i++) {
			System.out.print("Enter element "+(i+1)+":");
			int num=s.nextInt();
			arrsam[i]=num;
		}
		int arr[]= {1,2,3,4,5,67,99};
		System.out.println("Fourth Element :"+arr[3]);
		System.out.println("Fifth Element :"+arrsam[4]);

	}

}
