package ASSIGNMENT3;

public class Q10 {
	public static void main(String[] args) {
		System.out.println("Fibbo-nacci series is given below:-");
		for(int i=0;i<5;i++) {
			System.out.print(fibo(i)+" ");
		}
	}
	static int fibo(int n) {
		if(n==0||n==1) {
			return n;
		}
		else {
			return fibo(n-1)+fibo(n-2);
		}
	}
}
