package demo;

public class PalindromeNO {
	
	public void palindromeCheck(int no) {
		int original = no;
		int number = no;
		int reverse=0;
		
		while(number!=0) {
			int digit = number % 10;
			reverse = reverse * 10 +digit;
			number /= 10;
		}
		if(original==reverse) {
			System.out.println(original+" is Palindrome No.");
		}else {
			System.out.println("Not Palindrome No.");
		}
	}

	public static void main(String[] args) {
		PalindromeNO pn = new PalindromeNO();
		pn.palindromeCheck(124421);
	}

}
