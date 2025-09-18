package ASSIGNMENT3;
import java.util.Scanner;
public class Q8 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=sc.nextInt();
		System.out.println("Enter the power to be");
		int b=sc.nextInt();
		System.out.println("The number is"+pow(a,b));
	}
	static int pow(int x,int n) {
		if(n==0) {
			return 1;
		}
		else {
			return x*pow(x,n-1);
		}
	}
}
