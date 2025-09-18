package ASSIGNMENT2;
import java.util.Scanner;
class Person{
	String name;
	int age;
	public Person(String name,int age) {
		this.name=name;
		this.age=age;
	}
}
class EMPLOYEE extends Person{
	int eid;
	int salary;
	public EMPLOYEE(String name,int age,int eid,int salary) {
		super(name,age);
		this.eid=eid;
		this.salary=salary;
	}
	public void dispaydetails() {
		System.out.println("Employee Details");
		System.out.println("Name of the Employee"+name);
		System.out.println("Age of the Employee"+age);
		System.out.println("Employee Id:"+eid);
		System.out.println("Salary"+salary);
	}
	
}
public class HQ2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name of the employee");
		String a=sc.nextLine();
		System.out.println("Enter the age of the employee");
		int b=sc.nextInt();
		System.out.println("Enter the employee Id");
		int c=sc.nextInt();
		System.out.println("Enter the salary of the employee");
		int d=sc.nextInt();
		EMPLOYEE person=new EMPLOYEE(a,b,c,d);
		person.dispaydetails();
	}
}
