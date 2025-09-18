package ASSIGNMENT2;
import java.util.Scanner;
class Car{
	String model;
	int year;
	public void setDetails(String model,int year) {
		this.model=model;
		this.year=year;
	}
	public void displayDetails() {
		System.out.println("The model is"+model);
		System.out.println("The year is"+year);
	}
	public int getyear(){
		return year;
	}
}
public class Q1 {
	public static void main(String[] args) {
		Car car1=new Car();
		car1.setDetails("Toyota",2020);
		
		Scanner sc=new Scanner(System.in);
		Car car2=new Car();
		System.out.println("Enter the model");
		String model=sc.nextLine();
		System.out.println("Enter the year");
		int year=sc.nextInt();
		car2.setDetails(model,year);
		
		System.out.println("Details of Car-1");
		car1.displayDetails();
		System.out.println("Details of Car-2");
		car2.displayDetails();
		
		if(car1.getyear()>car2.getyear()) {
			System.out.println("Car 1 is newer");
		}else if(car1.getyear()<car2.getyear()){
			System.out.println("Car 2 is newer");
		}else {
			System.out.println("Both cars are equal");
		}
	}
}
