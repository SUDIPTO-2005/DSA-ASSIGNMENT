package ASSIGNMENT2;
import java.util.Scanner;
class SHAPE{
	public double getarea() {
		return 0;
	}
}
class Square extends SHAPE{
	int side;
	public Square(int side) {
		this.side=side;
	}
	public double getarea() {
		return side*side;
	}
	public void displayarea() {
		System.out.println("Area of Square"+getarea());
	}
}
class Triangle extends SHAPE{
	int base;
	int height;
	public Triangle(int base,int height) {
		this.base=base;
		this.height=height;
	}
	public double getarea() {
		return 0.5*base*height;
	}
	public void displayarea() {
		System.out.println("Area of the Triangle"+getarea());
	}
}
class CIRCLE extends SHAPE{
	int radius;
	public CIRCLE(int radius) {
		this.radius=radius;
	}
	public double getarea() {
		return Math.PI*radius*radius;
	}
	public void displayarea() {
		System.out.println("Area of the Circle");
	}
}
public class Q5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the side of square");
		int a=sc.nextInt();
		Square square=new Square(a);
		System.out.println("Enter the base of triangle");
		int b=sc.nextInt();
		System.out.println("Enter the height of triangle");
		int c=sc.nextInt();
		Triangle triangle=new Triangle(b,c);
		System.out.println("Enter the radius of Circle");
		int d=sc.nextInt();
		CIRCLE circle=new CIRCLE(d);
		square.displayarea();
		triangle.displayarea();
		circle.displayarea();
	}
}
