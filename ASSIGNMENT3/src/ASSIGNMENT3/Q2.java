package ASSIGNMENT3;
import java.util.Scanner;
public class Q2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String a[]=new String[4];
		for(int i=0;i<4;i++) {
			System.out.println("Enter the color");
			a[i]=sc.nextLine();
		}
		try {
			int b=Integer.parseInt(a[0]);
		}
		catch(NumberFormatException e) {
			System.out.println(e);
		}
		try {
			a[4]="Red";
		}
		catch(ArrayIndexOutOfBoundsException o) {
			System.out.println(o);
		}
		System.out.println("Favourite Color");
		for(int i=0;i<4;i++) {
			System.out.println(a[i]);
		}

	}
}
