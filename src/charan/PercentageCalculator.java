package charan;
import java.util.Scanner;

public class PercentageCalculator {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		int total=0;
		System.out.println("Enter no. of subjects:");
		int subs= sc.nextInt();
	
		int arr[] = new int[subs];
		for(int i=0;i<subs;i++)
		{
			System.out.println("Enter marks in subject "+(i+1)+" :");
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<subs;i++) {
			total=total+arr[i];
		}
        float maxMarks = subs * 100;
        float per = (total / maxMarks) * 100;
		System.out.println("Percentage obtained is:"+per);
		sc.close();
		}
}
