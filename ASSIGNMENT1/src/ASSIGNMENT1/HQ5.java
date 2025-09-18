package ASSIGNMENT1;
import java.util.Random;
public class HQ5 {
	public static void main(String[] args) {
		Random random=new Random();
		int a[][]=new int[4][4];
		for (int i=0;i<4;i++) {
			for(int j=0;j<4;j++) {
				a[i][j]=random.nextInt(2);
			}
		}
		
		System.out.println("The matrix is");
		for(int i=0;i<4;i++) {
			for(int j=0;j<4;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		
		int maxRowones=0;
		int maxRowIndex=0;
		for(int i=0;i<4;i++) {
			int Rowones=0;
			for(int j=0;j<4;j++) {
				if(a[i][j]==1) {
					Rowones++;
				}
			}
			if(Rowones>maxRowones) {
				maxRowones=Rowones;
				maxRowIndex=i;
			}
		}
		
		int maxColones=0;
		int maxColIndex=0;
		for(int j=0;j<4;j++) {
			int Colones=0;
			for(int i=0;i<4;i++) {
				if(a[i][j]==1) {
					Colones++;
				}
			}
			if(Colones>maxColones) {
				maxColones=Colones;
				maxColIndex=j;
			}
		}
		
		System.out.println("The largest Row Index"+maxRowIndex);
		System.out.println("The largest Coloum Index"+maxColIndex);
	}
}
