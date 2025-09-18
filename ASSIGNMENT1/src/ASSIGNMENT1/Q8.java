package ASSIGNMENT1;
import java.util.Scanner;
public class Q8 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows");
		int a=sc.nextInt();
		System.out.println("Enter number of columns");
		int b=sc.nextInt();
		System.out.println("Enter the elements");
		int arr[][]=new int[a][b];
		for (int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		 int sum=0;
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				sum+=arr[i][j];
			}
		}
		System.out.println("Sum of the element  is"+sum);
	}
}
