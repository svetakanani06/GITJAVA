package demo;

public class Prime {

	public void primeCheck(int no) {
		boolean flag = false;
		for(int i=2;i<=no/2;i++) {
			if(no % i == 0) {
				System.out.println("Not prime no."+i);
				break;
			}else {
				flag = true;
			}
		}
		if(flag) {
			System.out.println(no+ " is prime no.");
		}
	}
	public static void main(String[] args) {
		Prime prime = new Prime();
		prime.primeCheck(14);
	}

}
