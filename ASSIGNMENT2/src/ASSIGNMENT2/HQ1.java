package ASSIGNMENT2;
import java.util.Scanner;
class STUDENT{
	int roll;
	String name;
	double Dsa_marks;
	void getdata(Scanner sc) {
		System.out.println("Enter the roll number");
		roll=sc.nextInt();
		System.out.println("Enter the name");
		name=sc.nextLine();
		sc.nextLine();
		System.out.println("Enter the dsa marks");
		Dsa_marks=sc.nextDouble();
	}
	void showdata(){
		System.out.println(roll+" "+name+" "+Dsa_marks);
	}
}
public class HQ1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		STUDENT student[]=new STUDENT[5];
		double highest=0;
		for(int i=0;i<5;i++) {
			student[i]=new STUDENT();
			student[i].getdata(sc);
			highest=Math.max(highest,student[i].Dsa_marks);
			System.out.println("Student with highest DSA marks");
			for(STUDENT s:student) {
				if(s.Dsa_marks==highest) {
					s.showdata();
				}
			}
		}
	}
}
