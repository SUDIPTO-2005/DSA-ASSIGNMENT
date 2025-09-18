package ASSIGNMENT6;
import java.util.Scanner;
public class Array {
	public static final int max=5;
	public static int push(int S[],int top) {
		Scanner sc=new Scanner(System.in);
		if(isFull(top)) {
			System.out.println("Stack Overflow");
			return top;
		}
		top++;
		System.out.println("Enter a data to be add");
		S[top]=sc.nextInt();
		return top;
	}
	public static boolean isFull(int top) {
		return top==max-1;
	}
	public static int pop(int S[],int top) {
		if(isEmpty(top)) {
			System.out.println("Stack underflow");
			return -1;
		}
		System.out.println("Deleted item is"+S[top]);
		top--;
		return top;
	}
	public static boolean isEmpty(int top) {
		return top==-1;
	}
	public static void display(int S[],int top) {
		if(top==-1) {
			System.out.println("Empty Stack");
		}
		int i=top;
		System.out.println("Elements are");
		while(i>0) {
			System.out.print(S[i]+" ");
			i--;
		}
		System.out.println();
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int Stack[]=new int[max];
		int top=-1;
		while(true) {
			System.out.println("0.EXIT");
			System.out.println("1.PUSH");
			System.out.println("2.POP");
			System.out.println("3.DISPLAY");
			System.out.println("Enter your choice");
			int ch=sc.nextInt();
			switch(ch) {
			case 0:System.exit(0);
			case 1:top=push(Stack,top);
			break;
			case 2:top=pop(Stack,top);
			break;
			case 3:display(Stack,top);
			break;
			default:System.out.println("Wrong choice enter a valid choice");
			}
		}
	}
}
