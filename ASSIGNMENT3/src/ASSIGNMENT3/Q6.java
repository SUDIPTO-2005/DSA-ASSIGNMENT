package ASSIGNMENT3;

public class Q6 {
	public static <T> int count(T[] array,T item) {
		int c=0;
		for(int i=0;i<array.length;i++) {
			if(array[i].equals(item)) {
				c++;
			}
		}
		return c;
	}

	public static void main(String[] args) {
		String[] i= {"Ram","Ram","Rajesh","Arun","Anish"};
		int q=count(i,"Ram");
		System.out.println("No of occurance"+q);
	}
}
