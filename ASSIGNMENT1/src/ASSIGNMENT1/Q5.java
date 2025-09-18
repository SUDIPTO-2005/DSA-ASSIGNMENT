package ASSIGNMENT1;
import java.util.Scanner;
public class Q5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int a=sc.nextInt();
		System.out.println(sum_of_Digits(a));

	}
	public static int sum_of_Digits(int num) {
		while(num>=10) {
			int sum=0;
			while(num>0) {
				int r=num%10;
				sum=sum+r;
				num=num/10;
			}
			num=sum;	
		}
		return num;
	}
}
