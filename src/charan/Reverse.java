package charan;

import java.util.Scanner;
public class Reverse {

	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	String str;
	int i;
	System.out.println("Enter string:");
	str=sc.next();
	
	String reverse="";
	  for(i=str.length()-1;i>=0;i--)
	  {
		  reverse=reverse+str.charAt(i);
		  
	  }
	  System.out.println("The reverse is:"+reverse);
	}
}
