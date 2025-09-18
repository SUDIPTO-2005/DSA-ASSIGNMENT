package ASSIGNMENT1;
import java.util.Scanner;
public class Q6 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=sc.nextInt();
		System.out.println(isOdd(a));
	}
	public static boolean isOdd(int n) {
		return ((n&1)==1);
	}
}
