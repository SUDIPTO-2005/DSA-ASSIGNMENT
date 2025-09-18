package ASSIGNMENT3;

public class HQ7 {
	public static void main(String[] args) {
		int A[]= {7,2,9,4,1,5,8};
		int k=5;
		System.out.println("Originally array");
		printarray(A);
		rearrange(A,k);
		System.out.println("Rearranged Array");
		printarray(A);

	}
	public static void rearrange(int[] A,int k) {
		rearrangeRecursive(A,0,A.length-1,k);
	}
	private static void rearrangeRecursive(int A[],int left,int right,int k) {
		if(left>=right) {
			return;
		}
		if(A[left]>k && A[right]<=k) {
			int temp=A[left];
			A[left]=A[right];
			A[right]=temp;
			rearrangeRecursive(A,left+1,right-1,k);
		}
		else if(A[left]<=k) {
			rearrangeRecursive(A,left+1,right,k);
		}else {
			rearrangeRecursive(A,left,right-1,k);
		}
	}
	public static void printarray(int[] A) {
		for(int num:A) {
			System.out.print(num+" ");
		}
		System.out.println();
	}
}
