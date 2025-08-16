package charan;
import java.util.Scanner;

public class Program {

	public static void main(String[] args)
	{
Scanner sc=new Scanner(System.in);

String s;
System.out.println("Enter String:");
s=sc.next();

System.out.println("Enter character to search for");
char ch=sc.next().charAt(0);

for(int i=0;i<s.length();i++)
{
	
	if(s.charAt(i)==ch) {
		
		System.out.println("found character at index:"+i);
	      }
      } 

		
	}
}
