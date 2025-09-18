package ASSIGNMENT3;

public class HQ1 {
	public static void main(String[] args) {

		int result=gcd(45,30);
		System.out.println("Gcd of 45 and 30:"+result);

	}
	static int gcd(int m,int n) {
		if(n==0) {
			return m;
		}else {
			return gcd(n,m%n);
		}
	}
}
