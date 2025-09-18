package ASSIGNMENT3;

public class HQ6 {
	public static void main(String[] args) {
		String s="racecar";
		if(isPalindrome(s)) {
			System.out.println(s+" is Palindrome");
		}else {
			System.out.println(s+" is not Palindrome");
		}
	
	}
	public static boolean isPalindrome(String s) {
		if(s.length()<=1) {
			return true;
		}
		if (s.charAt(0)!=s.charAt(s.length()-1)){
			return false;
		}
		return isPalindrome(s.substring(1,s.length()-1));
	}
}
