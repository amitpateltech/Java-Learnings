package string;

public class StringBuilderDemo {
	public static void main(String []args) {
		StringBuilder s=new StringBuilder();
		System.out.println(s.length()+" "+ s.capacity());
		s.append("Patel");
		System.out.println(s.length()+" "+ s.capacity());
	}
}
