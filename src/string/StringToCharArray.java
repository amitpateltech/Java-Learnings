package string;

public class StringToCharArray {
	public static void main(String[]args) {
		String s="Amit";
		char []arr=s.toCharArray();
		for(char ch: arr) {
			System.out.print(ch+"   ");
		}
	}
}
