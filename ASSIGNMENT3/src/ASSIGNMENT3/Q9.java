package ASSIGNMENT3;

public class Q9 {
	public static void main(String[] args) {
		System.out.println("Reverse Number");
		rev(4735);
	}
	 static void rev(int n) {
		if(n<10) {
			System.out.print(n);
			return;
		}
		else {
			System.out.print(n%10);
			rev(n/10);
		}
	}
}
