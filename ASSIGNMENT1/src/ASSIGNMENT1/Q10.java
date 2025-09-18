package ASSIGNMENT1;
import java.util.Scanner;
public class Q10 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a 3*4 matrix");
		double arr[][]=new double[3][4];
		for(int i=0;i<3;i++) {
			for(int j=0;j<4;j++) {
				arr[i][j]=sc.nextDouble();
			}
		}
		
		for(int i=0;i<4;i++) {
			System.out.println("The sum of the element of column "+i+" is "+sumColumn(arr,i));
		}		
	}
	public static double sumColumn(double [][]m,int columnIndex) {
		double sum=0;
		for(int i=0;i<m.length;i++) {
			sum+=m[i][columnIndex];
		}
		return sum;
	}
}
