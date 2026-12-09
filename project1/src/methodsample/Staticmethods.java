package methodsample;

public class Staticmethods {

	public static void main(String[] args) {
		Staticmethods.disp();
		Staticmethods.data(23);
	}
	public static void disp() {
		System.out.println("DISPLAYING");
	}
	public static void data(int age) {
		System.out.println("AGE:"+age);
	}
}
