package ASSIGNMENT3;
import java.util.Scanner;
public class Q1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int luckynumber=sc.nextInt();
		try {
			check(luckynumber);
		}
		catch(NumberFormatException e) {
			System.out.println(e);
		}
	}
	public static void check(int n) {
		if(n<0) {
			throw new NumberFormatException("Negative Number");
		}
		else {
			System.out.println("The lucky number is"+n);
		}
	}
}
