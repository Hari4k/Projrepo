package Array;

public class Sumofelements {

	public static void main(String[] args) {
		int sum=0;
		int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
		for (int i=0;i<=2;i++) {
			for (int j=0;j<=2;j++) {		
				sum=sum+arr[i][j];
			}
		}
		System.out.println("SUM="+sum);
	}

}
