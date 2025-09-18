package ASSIGNMENT2;
import java.util.Scanner;
class Employee{
	String name;
	int salary;
	public Employee(String name,int salary) {
		this.name=name;
		this.salary=salary;
	}
	public void displayEmployee() {
		System.out.println("Name of the employee"+name);
		System.out.println("Salary "+salary);
	}
}
class Manager extends Employee{
	String department;
	public Manager(String name,int salary,String department) {
		super(name,salary);
		this.department=department;
	}
	public void displayManagerDetails(){
		System.out.println();
		super.displayEmployee();
		System.out.println("Department "+department);
	}
}
public class Q9 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the employee name");
		String s=sc.nextLine();
		System.out.println("Enter the employee salary");
		int a=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the department");
		String q=sc.nextLine();
		Manager m=new Manager(s,a,q);
		m.displayManagerDetails();
	}
}
