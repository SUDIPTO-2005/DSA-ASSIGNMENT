package ASSIGNMENT3;

public class HQ3 {
	public static void main(String[] args) {
		int a=25;
		if(a==0) {
			System.out.println("0");
		}else {
			System.out.print("Binary of "+a+" is:");
			decimaltobinary(a);
		}

	}
	public static void decimaltobinary(int n) {
		if(n>0) {
			decimaltobinary(n/2);
			System.out.print(n%2);
		}
	}
}
