package ASSIGNMENT1;
import java.util.Scanner;
public class Q9 {
	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the no of rows");
		int a=sc.nextInt();
		System.out.println("Enter the no of columb");
		int b=sc.nextInt();
		System.out.println("Enter the no of element ");
		double arr[][]=new double[a][b];
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				arr[i][j]=sc.nextDouble();
			}
		}
		System.out.println("Sum of the element in the major diagonal is "+sumMajorDiagonal(arr));
	}
	public static double sumMajorDiagonal(double [][]m) {
		double sum=0;
		for(int i=0;i<m.length;i++) {
			sum+=m[i][i];
		}
		return sum;
	}
}
