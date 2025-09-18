package ASSIGNMENT6;
import java.util.Scanner;
class Node{
	int info;
	Node next;
}
public class LinkedList {
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 Node top;
		 top=null;
		 while(true)
		 {
		 System.out.println("****MENU****");
		 System.out.println("0:Exit");
		 System.out.println("1:Push");
		 System.out.println("2:Pop");
		 System.out.println("3:Display");
		 System.out.println("Enter your choice");
		 int choice=sc.nextInt();
		 switch(choice)
		 {
		 case 0:
		 System.exit(0);
		 case 1:
		 top=push(top);
		 break;
		 case 2:
			 top=pop(top);
			 break;
		 case 3:
			 display(top);
			 break;
		default:System.out.println("Wrong choice");
		 

	}
		 }
	}
	
	public static Node push(Node top) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the element of new node");
		int data=sc.nextInt();
		Node temp=new Node();
		temp.info=data;
		temp.next=top;
		top=temp;
		return top;
	}
	public static Node pop(Node top) {
		if(top==null) {
			System.out.println("Stack Underflow");
		}
		Node q=top;
		top=top.next;
		System.out.println("Delete node info data value"+q.info);
		return top;
	}
	public static void display(Node top) {
		Node p=top;
		if(top==null) {
			System.out.println("Stack Empty");
		}
		System.out.println("Node details");
		while(p!=null) {
			System.out.println(" "+p.info);
			p=p.next;
		}
	}
}
