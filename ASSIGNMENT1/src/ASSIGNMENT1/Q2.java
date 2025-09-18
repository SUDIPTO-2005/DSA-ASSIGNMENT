package ASSIGNMENT1;
import java.util.Scanner;
public class Q2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the weight");
		int w=sc.nextInt();
		System.out.println("Enter the height");
		int h=sc.nextInt();
		int b=BMI(w,h);
		if(b<18.5) {
			System.out.println("UnderWeight");
		}
		else if(18.5<=b && b>=24.9) {
			System.out.println("Normal Weight");
		}else if(25<=b && b>=29.9) {
			System.out.println("Over Weight");
		}
		else if(30<=b){
			System.out.println("Obese");
		}

	}
	public static int BMI(int W,int H) {
		return W/(H*H);
	}

}
