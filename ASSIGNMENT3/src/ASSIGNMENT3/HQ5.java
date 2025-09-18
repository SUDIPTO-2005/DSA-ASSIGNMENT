package ASSIGNMENT3;

public class HQ5 {
	public static void main(String[] args) {
		System.out.println("Reverse of pots&pans is:"+reverse("pots&pans"));

	}
	public static String reverse(String s) {
		if(s.isEmpty()) {
			return s;
		}else {
			return reverse(s.substring(1))+s.charAt(0);
		}
	}
}
