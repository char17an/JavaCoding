package charan;
import java.util.Scanner;

public class FindChar {
//program to check if a character is present in a string
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String s;
		System.out.println("Enter a string:");
		s=sc.next();
		
		char ch;
		System.out.println("Enter a character to search for: ");
		ch=sc.next().charAt(0);
		
		int len=s.length();
		
		int flag=0;
		for(int i=0;i<len;i++) {
			if(s.charAt(i)==ch) {
				System.out.println("Found");
			   flag=1;
					}
		}
			if(flag==0) {
					System.out.println("Not found");		
			}
		
	}
}
