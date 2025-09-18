package ASSIGNMENT3;
import java.util.Scanner;
class MarksOutofBoundException extends Exception{
	MarksOutofBoundException(String str){
		super(str);
	}
}
class Student{
	String name;
	int marks;
	void getdata() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name of the Student");
		name=sc.nextLine();
		System.out.println("Enter the marks of the Student");
		marks=sc.nextInt();
	}
	void display() {
		System.out.println("Name of the Student"+name);
		System.out.println("Marks of the Student"+marks);
	}
}
public class Q3 {
	public static void main(String[] args) {
		Student o =new Student();
		o.getdata();
		try {
			if(o.marks>100) {
				throw new MarksOutofBoundException("Marks should ne lesss than 100");
			}
			else {
				o.display();
			}
		}
		catch (MarksOutofBoundException e){
			System.out.println(e);
		}
	}
}
