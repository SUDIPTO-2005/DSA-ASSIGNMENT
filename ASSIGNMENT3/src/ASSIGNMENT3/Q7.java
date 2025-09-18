package ASSIGNMENT3;
import java.util.Scanner;
public class Q7 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=sc.nextInt();
		System.out.println("Factorial of the number"+fact(a));
	}
	static int fact(int n) {
		if(n==0) {
			return 1;
		}else {
			return n*fact(n-1);
		}
	}
}
