package charan;
import java.util.Scanner;

public class Banking {
	
	double balance=0.0;
	
	 void deposit(double deposit_amt) {
	
		System.out.println(deposit_amt+"Deposited.");
	     balance=balance+deposit_amt;	
	}
	
	void withdrawl(double withdrawl_amt)
	{
		System.out.println(withdrawl_amt+"Withdrawn successfully.");
	    balance=balance-withdrawl_amt;
	}
	
	 void balance_amt()
	 {
		 System.out.println("Balance is:"+balance);
	 }

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		Banking obj=new Banking();
		
		System.out.println("Enter amount to be deposited:");
		double deposit_amt=sc.nextDouble();
	
		obj.deposit(deposit_amt);
		
		System.out.println("Enter amount to be withdrawn:");
		double withdrawl_amt=sc.nextDouble();
		
		obj.withdrawl(withdrawl_amt);
		
		obj.balance_amt();
		
		sc.close();
	}
}
