package charan;

public class Reverse1 {

	//same program just to practise
	
	public static void main(String[] args) {
		
		String s="hyderabad";
		System.out.println("the string is:"+s);
		
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
		}
		System.out.println("Reverse is:"+rev);
	}
}
