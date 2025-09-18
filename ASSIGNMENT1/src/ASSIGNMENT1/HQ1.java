package ASSIGNMENT1;
import java.util.Scanner;
public class HQ1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		System.out.println("Enter a number");
		int b=sc.nextInt();
		System.out.println("Enter a number");
		int c=sc.nextInt();
		if(a+b==c) {
			System.out.println("a+b=c");
		}else if(a==b-c) {
			System.out.println("a=b-c");
		}else if(a*b==c){
			System.out.println("a*b=c");
		}	
	}
}
