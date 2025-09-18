package ASSIGNMENT2;
class Deposit{
	long Principal;
	int Time;
	double Rate;
	double Total_amt;
	public Deposit() {
		this.Principal=0;
		this.Time=0;
		this.Rate=0;
		cal_amt();
	}
	public Deposit(long Principal,int Time,double Rate) {
		this.Principal=Principal;
		this.Time=Time;
		this.Rate=Rate;
		cal_amt();
	}
	public Deposit(long Principal,int Time) {
		this.Principal=Principal;
		this.Time=Time;
		this.Rate=5.0;
		cal_amt();
	}
	public Deposit(long Principal,double Rate) {
		this.Principal=Principal;
		this.Time=1;
		this.Rate=Rate;
		cal_amt();
	}
	public void cal_amt() {
		Total_amt=Principal+(Principal*Rate*Time)/100;
	}
	public void displaydetails() {
		System.out.println("Principal"+Principal);
		System.out.println("Time"+Time);
		System.out.println("Rate"+Rate);
		System.out.println("Total Amount"+Total_amt);
	}
}
public class Q4 {
	public static void main(String[] args) {
		Deposit d1=new Deposit();
		d1.displaydetails();
		
		Deposit d2=new Deposit(5000,5,5);
		d2.displaydetails();
		
		Deposit d3=new Deposit(5000,10);
		d3.displaydetails();
		
		Deposit d4=new Deposit(5000,5);
		d4.displaydetails();
	}
}
