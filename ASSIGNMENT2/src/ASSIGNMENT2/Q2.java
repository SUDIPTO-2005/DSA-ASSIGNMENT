package ASSIGNMENT2;
import java.util.Scanner;
class Complex{
	int real;
	int img;
	public void setData(int real,int img) {
		this.real=real;
		this.img=img;
	}
	public void display() {
		System.out.println(real+"+"+img+"i");
	}
	public static Complex add(Complex c1,Complex c2) {
		Complex result=new Complex();
		result.real=c1.real+c2.real;
		result.img=c1.img+c2.img;
		return result;
	}
}
public class Q2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Complex c1=new Complex();
		System.out.println("Enter the real  number of first complex number");
		int real1=sc.nextInt();
		System.out.println("Enter the img number of first complex number");
		int img1=sc.nextInt();
		c1.setData(real1,img1);
		Complex c2=new 	Complex();
		System.out.println("Enter the real number of second complex number");
		int real2=sc.nextInt();
		System.out.println("Enter the img number of second number");
		int img2=sc.nextInt();
		c2.setData(real2,img2);
		System.out.println("Sum of the Complex");
		Complex sum=Complex.add(c1,c2);
		System.out.println("Enter the complex number-1");
		c1.display();
		System.out.println("Enter the complex number-2");
		c2.display();
		System.out.println("Sum of the complex number");
		sum.display();
	}
}
