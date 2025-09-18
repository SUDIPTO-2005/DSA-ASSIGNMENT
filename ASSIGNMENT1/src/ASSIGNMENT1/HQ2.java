package ASSIGNMENT1;
import java.util.Scanner;
public class HQ2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] lines = new String[100];  // max 100 lines
        int count = 0;

        System.out.println("Enter lines (empty line to finish):");
        while (true) {
            String line = sc.nextLine();
            if (line.isEmpty()) break;
            if (count < 100) {
                lines[count] = line;
                count++;
            } else {
                System.out.println("Maximum lines reached!");
                break;
            }
        }

        System.out.println("Reversed lines:");
        for (int i = count - 1; i >= 0; i--) {
            System.out.println(lines[i]);
        }
    }
}
