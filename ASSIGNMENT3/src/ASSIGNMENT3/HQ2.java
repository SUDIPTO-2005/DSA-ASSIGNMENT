package ASSIGNMENT3;

public class HQ2 {
	public static void main(String[] args) {
		int arr[]= {5,6,7,8,9,10,12,11,13};
		int key=10;
		int result=BinarySearch(arr,0,arr.length-1,key);
		if (result == -1)
            System.out.println("Element not found.");
        else
            System.out.println("Element found at index: " + result);
	}
	static int BinarySearch(int A[],int l,int r,int x) {
		if(r>l) {
			int mid=l+(r-l)/2;
			if(A[mid]==x) {
				return mid;
			}else if(A[mid]>x) {
				return BinarySearch(A,l,mid-1,x);
			}else {
				return BinarySearch(A,mid-1,r,x);
			}
		}
		return -1;
	}
}
