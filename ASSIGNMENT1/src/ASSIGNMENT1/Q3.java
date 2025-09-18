package ASSIGNMENT1;
import java.util.Scanner;
public class Q3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=sc.nextInt();
		int sum=0,product=1;
		while(a>0) {
			int r=a%10;
			sum+=r;
			product*=r;
			a/=10;
		}
		if(sum==product) {
		System.out.println("spy number");
		}
		else {
			System.out.println("Not spy Number");
		}

	}
}
