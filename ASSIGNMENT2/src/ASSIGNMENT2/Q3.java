package ASSIGNMENT2;
import java.util.Scanner;
class Book{
	int bookid;
	double price;
	int quantity;
	static double totalamount=0;
	Book(int bookid,double price,int quantity){
		this.bookid=bookid;
		this.price=price;
		this.quantity=quantity;
		totalamount+=calculatetotalcost();
	}
	public double calculatetotalcost() {
		return price*quantity;
	}
	public void displayDetails() {
		System.out.println("Book Id"+bookid);
		System.out.println("Price"+price);
		System.out.println("Quantity"+quantity);
	}
	
	public static double gettotalamount(){
		return totalamount;
	}
}
public class Q3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Book b[]=new Book[5];
		for(int i=1;i<5;i++) {
			System.out.println("Enter the details of Book-"+i);
			int bid=sc.nextInt();
			double pri=sc.nextDouble();
			int qty=sc.nextInt();
			b[i]=new Book(bid,pri,qty);			
		}
		for(int i=1;i<5;i++) {
			b[i].displayDetails();
		}
		System.out.println("Total Amount"+Book.gettotalamount());
	}
}
