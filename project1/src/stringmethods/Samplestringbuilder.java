package stringmethods;

public class Samplestringbuilder {

	public static void main(String[] args) {
		StringBuilder s=new StringBuilder("Good");
		System.out.println(s);
		System.out.println(s.append("Morning"));
		System.out.println(s.insert(0,"Hello"));
		System.out.println(s.delete(5,9));
//		System.out.println(s.reverse());
		System.out.println(s.deleteCharAt(3));
		System.out.println(s.replace(0,6,"Hello"));
		System.out.println(s.charAt(0));
//		System.out.println(s);

	}
}
