package stringmethods;

public class Methodss {

	public static void main(String[] args) {
		String s1="First string";
		String s2="Second string";
		String s3="Third string";
		System.out.println(s1.length());
		String s4=s1.concat("\t").concat(s2).concat("\t".concat(s3));
		System.out.println(s4);
		System.out.println(s1.equals(s3));
		System.out.println(s1.equalsIgnoreCase(s1));
		System.out.println(s4.contains(s1));
		System.out.println(s4.toLowerCase());
		System.out.println(s4.toUpperCase());
		System.out.println(s4.startsWith(s1));
		System.out.println(s4.endsWith("G"));
		System.out.println(s4.trim());
		System.out.println(s4.isEmpty());
		System.out.println(s4.charAt(10));
		System.out.println(s4.replace('s','f'));
	}
}
