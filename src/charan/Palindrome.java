package charan;

public class Palindrome {

	public static void main(String[] args)
	{
		int num=1234;
		String s=Integer.toString(num);
		
		int length=s.length();
		int flag=1;
		
		System.out.println("The string is:"+s);
		for(int i=0;i<length;i++) {
			if(s.charAt(i)!=s.charAt(length-1-i)) {
				flag=0;
			}
		}
		
		if(flag==1)
			System.out.println("It is a palindrome");
		else
			System.out.println("it is not a palindrome");
	}
}
