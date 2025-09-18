package ASSIGNMENT2;
import java.util.Scanner;
class Student {
    String name;
    int roll;
    public Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }
    public void showDetails() {
        System.out.println("Name of the Student: " + name);
        System.out.println("Roll number of the Student: " + roll);
    }
}
class Test extends Student {
    int mark1;
    int mark2;
    public Test(String name, int roll, int mark1, int mark2) {
        super(name, roll); 
        this.mark1 = mark1;
        this.mark2 = mark2;
    }  
    public void showDetails() {
        super.showDetails();  
        System.out.println("Mark 1: " + mark1);
        System.out.println("Mark 2: " + mark2);
    }
}
interface Sport {
    int score1 = 10;
    int score2 = 15;
}
class Result extends Test implements Sport {
    public Result(String name, int roll, int mark1, int mark2) {
        super(name, roll, mark1, mark2);
    }

    public void displayTotal() {
        int total = mark1 + mark2 + score1 + score2;
        System.out.println("Grand Total Marks: " + total);
    }
}
public class Q10 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name of the student:");
        String name = sc.nextLine();

        System.out.println("Enter the Roll number:");
        int roll = sc.nextInt();

        System.out.println("Enter the mark 1:");
        int mark1 = sc.nextInt();

        System.out.println("Enter the mark 2:");
        int mark2 = sc.nextInt();

        Result r = new Result(name, roll, mark1, mark2);
        r.showDetails(); 
        r.displayTotal(); 
    }
}
