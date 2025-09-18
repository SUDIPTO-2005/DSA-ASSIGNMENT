package ASSIGNMENT1;
import java.util.Scanner;
public class Q1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int c=sc.nextInt();
		if(c<=2) {
			System.out.println("Please enter number greateer than 2");
			return;
		}
		int e=0;
		while(c>=2) {
			c/=2;
			e++;
		}
		System.out.println("Number must be divided by"+e);

	}

}
