package charan;

public class A extends B
{
	//method overriding
	public void show()
{
	System.out.println("In A show");
	
}

public static void main(String[] args)
{
	A obj=new A();
	obj.show();
}
}


