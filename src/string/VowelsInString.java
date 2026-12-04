package string;

public class VowelsInString {
	public static void main(String []args) {
		String s="amit patel";
		int count=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u') {
				System.out.print(s.charAt(i));
				count++;
			}
		}
		System.out.print("   Numbers Of Vowels "+count);
	}
}
