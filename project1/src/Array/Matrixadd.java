package Array;

public class Matrixadd {

	public static void main(String[] args) {
		int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
		int arrr[][]= {{3,4,5},{6,4,2},{1,2,0}};
		int finarr[][]=new int[3][3];
		for (int i=0;i<=2;i++) {
			for (int j=0;j<=2;j++) {		
				finarr[i][j]=arr[i][j]+arrr[i][j];
			}
		}
		for (int i=0;i<=2;i++) {
			for (int j=0;j<=2;j++) {		
				System.out.print(finarr[i][j]+"\t");
			
			}
			System.out.println(" ");
		}

	}

}
