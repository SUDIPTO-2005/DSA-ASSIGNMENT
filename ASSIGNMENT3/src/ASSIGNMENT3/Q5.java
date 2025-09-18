package ASSIGNMENT3;
public class Q5 {
	public static <T> void inputarray(T[] array){
		for(T element:array) {
			System.out.print(element+" ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
	String[] i= {"Ram","Arun","Pankaj"};
	Integer[] a= {12,13,14,15};
	Character[] k= {'a','b','c','d'};
	inputarray(i);
	inputarray(a);
	inputarray(k);
}
}
