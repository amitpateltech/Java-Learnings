package string;
public class StringBuilderDemo {
	public static void main(String []args) {
//		String s="Amit";
//		StringBuilder sb=new StringBuilder(s);
	//	sb.deleteCharAt(2);
	
//		int i=0;
//		int j=sb.length()-1;
//		while(i<j) {
//			char temp1=sb.charAt(i);
//			char temp2=sb.charAt(j);
//			sb.setCharAt(i, temp2);
//			sb.setCharAt(j, temp1);
//			i++;
//			j--;
//}
		String s="Amit";
		StringBuilder sb=new StringBuilder(s);
		sb.reverse();
		s=sb.toString();
		System.out.print(s);
		
	}
}
