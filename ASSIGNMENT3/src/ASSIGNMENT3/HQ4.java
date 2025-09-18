package ASSIGNMENT3;

public class HQ4 {
	public static void main(String[] args) {
		System.out.println("Product of 5 and 6 is "+product(5,6));

	}
	static int product(int n,int m) {
		if(m==0) {
			return 0;
		}else {
			return n+product(n,m-1);
		}
	}
}
