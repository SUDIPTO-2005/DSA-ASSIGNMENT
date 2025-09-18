package ASSIGNMENT2;
import java.util.Scanner;
class Vehicle{
	String model;
	int year;
	public Vehicle(String model,int year) {
		this.model=model;
		this.year=year;
	}
}
class CAR extends Vehicle{
	int carId;
	int price;
	public CAR(String model,int year,int carId,int price) {
		super(model,year);
		this.carId=carId;
		this.price=price;
	}
	public void carDisplay(){
		System.out.println("Vehicle model:"+model);
		System.out.println("Vehicle year"+year);
		System.out.println("Vehicle Id"+carId);
		System.out.println("Vehicle price"+price);
	}
}
public class Q6 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the model of the car");
		String a=sc.nextLine();
		System.out.println("Enter the year of manufacturing");
		int b=sc.nextInt();
		System.out.println("Enter the Car Id");
		int c=sc.nextInt();
		System.out.println("Enter the price of the vehicle");
		int d=sc.nextInt();
		CAR vechicle=new CAR(a,b,c,d);
		vechicle.carDisplay();
	}
}
