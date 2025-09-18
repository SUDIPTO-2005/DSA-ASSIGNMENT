package ASSIGNMENT7;
import java.util.Scanner;
class Node{
	int info;
	Node next;
}
public class LinkedList {
	public static void main(String[] args) {
		Node rear=null;
		Node front=null;
		Scanner sc=new Scanner(System.in);
		while(true) {
			   System.out.println("****MENU****"); 
			   System.out.println("0:Exit"); 
			   System.out.println("1:Insert"); 
			   System.out.println("2:Delete"); 
			   System.out.println("3:Display"); 
			   System.out.println("Enter your choice"); 
			   int choice=sc.nextInt(); 
			   switch(choice) {
			   case 0:System.exit(0);
			   break;
			   case 1:rear=insert(rear,front);
			   if(front==null) {
				   front=rear;
			   }
			   break;
			   case 2:front=delete(rear,front);
			   if(front==null) {
				   rear=null;
			   }
			   break;
			   case 3:display(front);
			   break;
			   default: System.out.println("Wrong chooice");
			   break;
			   }
		}

	}
	public static Node insert(Node rear,Node front) {
		Scanner sc=new Scanner(System.in);
		Node temp=new Node();
		System.out.println("Enter the element");
		temp.info=sc.nextInt();
		temp.next=null;
		if(rear==null || front==  null) {
			rear=front=temp;
		}
		else {
			rear.next=temp;
			rear=temp;
		}
		return rear;
		
		
	}
	public static Node delete(Node rear,Node front) {
		if(front==null) {
			System.out.println("Underflow");
			return null;
		}
		System.out.println("Deleted item is"+front.info);
		front=front.next;
		if(front==null) {
			rear=null;
		}
		return front;
	}
	public static void display(Node front) {
		if(front==null) {
			System.out.println("QUEUE IS EMPTY");
			return;
		}
		Node temp=front;
		while(temp!=null) {
			System.out.println(temp.info+" ");
			temp=temp.next;
		}
		System.out.println();
	}
}
