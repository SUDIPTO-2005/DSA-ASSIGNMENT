package ASSIGNMENT7;
import java.util.Scanner;
public class Array {
	public static final int max=5;
	public static int front=-1;
	public static int rear=-1;
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int queue[]=new int[max];
		while(true) {
			   System.out.println("***MENU***"); 
			   System.out.println("0: Exit"); 
			   System.out.println("1: Insert"); 
			   System.out.println("2: Delete"); 
			   System.out.println("3: Display"); 
			   System.out.println("Enter your choice"); 
			   int choice=sc.nextInt(); 
			   switch(choice) {
			   case 0:System.exit(0);
			   case 1:insert(queue);
			   break;
			   case 2:delete(queue);
			   break;
			   case 3:display(queue);
			   break;
			   default:System.out.println();
			   }
		}

	}
	public static void insert(int Q[]) {
		Scanner sc=new Scanner(System.in);
		if(isfull()) {
			System.out.println("Queue is full");
			return;
		}
		rear=rear+1;
		System.out.println("Enter the element ");
		Q[rear]=sc.nextInt();
		if(rear==0) {
			front=0;
		}
	}
	public static void delete(int Q[]) {
		if(isempty()) {
			System.out.println("Underflow");
			return;
		}
		front=front+1;
		if(front>rear) {
			front=-1;
			rear=-1;
		}
	}
	public static void display(int Q[]) {
		if(front==-1) {
			System.out.println("Queue is empty");
			return;
		}
		for(int i=front;i<=rear;i++) {
			System.out.println(Q[i]);
		}
		System.out.println();
	}
	public static boolean isfull() {
		return rear==max-1;
	}
	public static boolean isempty() {
		if(rear==-1||front==-1) {
			return true;
		}else {
			return false;
		}
	}
}
