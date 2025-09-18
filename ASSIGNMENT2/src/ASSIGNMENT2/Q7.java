package ASSIGNMENT2;
import java.util.Scanner;
class Shape{
	String color;
	public Shape(String color) {
		this.color=color;
	}
	public String getcolor(String color) {
		return color;
	}
}
class Circle extends Shape{
	int radius;
	public Circle(String color,int radius) {
		super(color);
		this.radius=radius;
	}
	public double area(int radius) {
		return radius*radius*Math.PI;
	}
	public void display() {
		System.out.println("Circle");
		System.out.println("Color of Circle"+getcolor(color));
		System.out.println("Radius of the Circle"+radius);
		System.out.println("Area of the Circle"+area(radius));
	}
}
class Rectangle extends Shape{
	double length;
	double width;
	public Rectangle(String color,double length,double width) {
		super(color);
		this.length=length;
		this.width=width;
	}
	public double area(double length,double width) {
		return length*width;
	}
	public void display() {
		System.out.println("Rectangle");
		System.out.println("Color of Rectangle"+getcolor(color));
		System.out.println("Length of the Rectangle"+length);
		System.out.println("Width of the Rectangle"+width);
		System.out.println("Area of the Rectangle"+area(length,width));
	}
	
}
public class Q7 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the color of Circle");
		String color=sc.nextLine();
		System.out.println("Enter the radius of the Circle");
		int radius=sc.nextInt();
		Circle circle=new Circle(color,radius);
		circle.display();
		sc.nextLine();
		System.out.println("Enter the color of Rectangle");
		String color1=sc.nextLine();
		System.out.println("Enter the length of rectangle");
		double length=sc.nextDouble();
		System.out.println("Enter the Width of rectangle");
		double width=sc.nextDouble();
		Rectangle rectangle=new Rectangle(color1,length,width);
		rectangle.display();
	}
}
