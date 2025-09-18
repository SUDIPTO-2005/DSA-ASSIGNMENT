package ASSIGNMENT1;
import java.util.Scanner;
public class HQ3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the length of the array");
		int n=sc.nextInt();
		int a[]=new int[n];
		int b[]=new int[n];
		int c[]=new int[n];
		
		System.out.println("Enter the element in first Array");
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		
		System.out.println("Enter the element in Second Array");
		for(int i=0;i<n;i++) {
			b[i]=sc.nextInt();
		}
		
		for(int i=0;i<n;i++) {
			c[i]=a[i]*b[i];
		}
		
		System.out.println("The dot product of two array");
		for(int i=0;i<n;i++) {
			System.out.print(c[i]+" ");
		}
		
	}
}
