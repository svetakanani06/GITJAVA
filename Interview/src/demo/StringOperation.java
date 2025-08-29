package demo;

public class StringOperation {

	public String reverseWord(String str) {
		String output ="";
		String[] arr = str.split(" ");
		for(int i=0;i<arr.length;i++) {
			String str1 = arr[i];
			for(int j = str1.length()-1; j >= 0; j--) {
				output += str1.charAt(j);
			}
			output+=" ";
		}
		return output.trim();
	}
	public static void main(String[] args) {
		StringOperation so = new StringOperation();
		String name = so.reverseWord("I am Student");
		String output = "I ma tnedutS";
		
		if(output.equals(name)) {
			System.out.println("name is same too same  as "+output);
		}else {
			System.out.println("not same");
			System.out.println(output);
			System.out.println(name);
		}
	}
}
