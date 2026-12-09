package basics;

public class Operators {

	public static void main(String[] args) {
		System.out.println("\n\nArithmetic operators\n");
		int b=10,a=22;
		boolean x=true,y=true;
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		System.out.println("\n\nRelational operators\n");
		System.out.println(a>b);
		System.out.println(a>=b);
		System.out.println(a<b);
		System.out.println(a<=b);
		System.out.println(a==b);
		System.out.println("\n\nLogical operators\n");
		System.out.println(x&&y);
		System.out.println(x||y);
		System.out.println(!y);
		System.out.println(!x);
		System.out.println("\n\nIncrement and decrement operators\n");
		a++;
		b--;
		System.out.println(a);
		System.out.println(b);
		System.out.println("\n\nAssignment operators\n");
		int c=b;
		System.out.println(c);		
	}

}
