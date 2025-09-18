package ASSIGNMENT1;
import java.util.Scanner;
public class HQ4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of rows & columns");
		int a=sc.nextInt();
		int b=sc.nextInt();
		double arr[][]=new double[a][b];
		double arr1[][]=new double[a][b];
		System.out.println("Enter the element for first Matrix");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				arr[i][j]=sc.nextDouble();
			}
		}
		System.out.println("Enter the element for second Matrix");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				arr1[i][j]=sc.nextDouble();
			}
		}
		double c[][] = sumMatrix(arr,arr1);
		System.out.println("Sum of the Matrix");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				System.out.print(c[i][j]+" ");
			}
			System.out.println();
		}
		}
	public static double[][] sumMatrix(double [][]q,double [][]w) {
		int r =q.length;
		int c=q.length;
		double [][]e=new double[r][c];
		
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				e[i][j]=q[i][j]+w[i][j];
			}
		}
		return e;
	}
}
