package ASSIGNMENT1;
import java.util.Scanner;
public class Q7 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of element");
		int n=sc.nextInt();
		System.out.println("Enter the elements");
		int a[]=new int[n];
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
		}
		int max=0,min=0;
		int maxocc=0,minocc=0;
		int maxpos=0,minpos=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
				maxocc=1;
				maxpos=i+1;
			}
			else if(a[i]==max) {
				maxocc++;
				}
			if(a[i]<min) {
				min=a[i];
				minocc=1;
				minpos=i+1;
			}
			else if(a[i]==min) {
				minocc++;
					minpos=i+1;
				}
		}
		System.out.println();
		System.out.println("Maximal element of Array is"+max+" and occurs "+maxocc+" times");
		System.out.println("Minimum element of Array is"+min+" and occurs"+minocc+" times");
		System.out.println("First occurance of maximal element is at position"+maxpos);
		System.out.println("Last occurance of minimum element is at position"+minpos);
	}
}
