package ASSIGNMENT2;
import java.util.Scanner;
interface Flyable{
	void fly();
}
interface Swimmable{
	void swim();
}
class Duck implements Flyable,Swimmable{
	String name;
	public Duck(String name) {
		this.name=name;
	}
	public void fly() {
		System.out.println(name+" is flying");
	}
	public void swim() {
		System.out.println(name+" is swimming");
	}
	public void displayDetails() {
		System.out.println("Duck name is"+name);
		System.out.println("AAbilities");
		fly();
		swim();
	}
}
public class Q8 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name of the duck");
		String a=sc.nextLine();
		Duck duck=new Duck(a);
		duck.swim();
		duck.fly();
		duck.displayDetails();
	}
}
