package methodsample;
import java.util.*;
public class Car {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the car name color and model:");
		String nam=sc.nextLine();
		String col=sc.nextLine();
		int mod=sc.nextInt();
		Car.carinfo(nam, mod, col);
		Car.carinfo("Honda",2021, "Blue");
		sc.close();
	}
	public static void carinfo(String name,int model,String color) {
		System.out.println("Name:"+name);
		System.out.println("Model:"+model);
		System.out.println("Color:"+color);
	}
}
