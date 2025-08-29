package demo;

public class ArmstrongNo {
	
	public void ArmstrongCheck(int no) {
		int original = no;
		int sum =0;
		int digits = String.valueOf(no).length();
		
		int temp = no;
		while(temp!=0) {
			int digit = temp%10;
			sum+=Math.pow(digit, digits);
			temp/=10;
		}
		
		if(sum==original) {
			System.out.println("Armstrong no.");
		}else {
			System.out.println("Not Armstrong no.");
		}
	}

	public static void main(String[] args) {
		int no = 1634;
		ArmstrongNo an = new ArmstrongNo();
		an.ArmstrongCheck(no);

	}

}
